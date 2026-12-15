package com.lx.lxtoolsproject.http;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;

import com.lx.lxtoolsproject.utils.DefContextUtils;

import java.io.File;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;


public class BreakPointDownloadUtils {

    private static final String TAG = "AD_LOG";
    private static final int BUFFER_SIZE = 8 * 1024;
    private static final String TMP_SUFFIX = ".tmp";

    private static BreakPointDownloadUtils instance;

    public static BreakPointDownloadUtils getInstance() {
        if (instance == null) {
            synchronized (BreakPointDownloadUtils.class) {
                if (instance == null) {
                    instance = new BreakPointDownloadUtils();
                }
            }
        }
        return instance;
    }

    // 单线程池 串行执行下载任务
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    private final OkHttpClient client = new OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build();

    // 所有回调切到主线程
    private final Handler mainHandler = new Handler(Looper.getMainLooper());

    // 当前任务取消标记
    private volatile boolean canceled = false;
    // 当前正在执行的请求 取消时用于中断
    private volatile Call currentCall;

    /**
     * 下载文件（保存到应用外部私有目录 download 文件夹下）
     *
     * @param url      下载链接
     * @param listener 下载回调
     */
    public void download(String url, OnDownloadListener listener) {
        download(url, null, listener);
    }

    /**
     * 下载文件
     *
     * @param url      下载链接
     * @param saveDir  保存目录 null 则使用默认目录
     * @param listener 下载回调
     */
    public void download(final String url, final String saveDir, final OnDownloadListener listener) {
        canceled = false;
        executor.execute(new Runnable() {
            @Override
            public void run() {
                doDownload(url, saveDir, listener);
            }
        });
    }

    /** 取消当前下载 已下载部分保留 下次继续从断点下载 */
    public void cancel() {
        canceled = true;
        Call call = currentCall;
        if (call != null) {
            call.cancel();
        }
    }

    private void doDownload(String url, String saveDir, OnDownloadListener listener) {
        if (TextUtils.isEmpty(url)) {
            postFail(listener, new Exception("下载链接为空"));
            return;
        }

        Response response = null;
        InputStream in = null;
        RandomAccessFile raf = null;
        try {
            // 1. 准备保存目录
            File dir = getSaveDir(saveDir);
            if (!dir.exists() && !dir.mkdirs()) {
                postFail(listener, new Exception("创建下载目录失败"));
                return;
            }

            // 2. 目标文件与临时文件 断点即临时文件已下载的长度
            String fileName = getFileName(url);
            File saveFile = new File(dir, fileName);
            File tmpFile = new File(dir, fileName + TMP_SUFFIX);
            long offset = tmpFile.exists() ? tmpFile.length() : 0;

            // 3. 带 Range 头请求 从 offset 处继续下载
            Request request = new Request.Builder()
                    .url(url)
                    .header("Range", "bytes=" + offset + "-")
                    .build();
            Call call = client.newCall(request);
            currentCall = call;
            response = call.execute();

            if (canceled) {
                postCancel(listener);
                return;
            }

            // 4. 根据响应码判断是否支持断点续传
            long total;
            if (response.code() == 206) {
                // 206: 服务器支持断点 contentLength 为剩余大小 总大小 = 已下载 + 剩余
                total = offset + response.body().contentLength();
            } else if (response.code() == 200) {
                // 200: 服务器不支持续传（或资源已变更） 从头重新下载
                total = response.body().contentLength();
                offset = 0;
            } else {
                postFail(listener, new Exception("服务器响应异常 code=" + response.code()));
                return;
            }

            postStart(listener, total);

            // 5. 从 offset 处继续写入临时文件
            in = response.body().byteStream();
            raf = new RandomAccessFile(tmpFile, "rw");
            raf.seek(offset);

            byte[] buffer = new byte[BUFFER_SIZE];
            long current = offset;
            int len;
            int lastPercent = -1;
            while ((len = in.read(buffer)) != -1) {
                if (canceled) {
                    postCancel(listener);
                    return;
                }
                raf.write(buffer, 0, len);
                current += len;
                // 进度百分比变化才回调 避免过度刷新
                int percent = total > 0 ? (int) (current * 100 / total) : 0;
                if (percent != lastPercent) {
                    lastPercent = percent;
                    postProgress(listener, current, total, percent);
                }
            }

            // 6. 下载完成 临时文件重命名为正式文件
            if (saveFile.exists() && !saveFile.delete()) {
                postFail(listener, new Exception("删除旧文件失败"));
                return;
            }
            if (tmpFile.renameTo(saveFile)) {
                postComplete(listener, saveFile);
            } else {
                postFail(listener, new Exception("重命名下载文件失败"));
            }
        } catch (Exception e) {
            if (canceled) {
                postCancel(listener);
            } else {
                Log.e(TAG, "下载失败 url=" + url, e);
                postFail(listener, new Exception("下载失败", e));
            }
        } finally {
            // 释放资源 已下载部分保留在临时文件中
            closeQuietly(in);
            closeQuietly(raf);
            if (response != null) {
                response.close();
            }
            currentCall = null;
        }
    }

    /** 下载目录 默认为应用外部私有目录下的 download 文件夹 */
    private File getSaveDir(String saveDir) {
        if (!TextUtils.isEmpty(saveDir)) {
            return new File(saveDir);
        }
        File external = DefContextUtils.instance.getApplication()
                .getExternalFilesDir("download");
        if (external != null) {
            return external;
        }
        return new File(DefContextUtils.instance.getApplication().getFilesDir(), "download");
    }

    /** 从链接截取文件名 截不到则用 hash 值 */
    private String getFileName(String url) {
        String name = url;
        int queryIndex = name.indexOf('?');
        if (queryIndex > 0) {
            name = name.substring(0, queryIndex);
        }
        int slashIndex = name.lastIndexOf('/');
        if (slashIndex >= 0) {
            name = name.substring(slashIndex + 1);
        }
        if (TextUtils.isEmpty(name) || !name.contains(".")) {
            name = String.valueOf(url.hashCode());
        }
        return name;
    }

    private void closeQuietly(java.io.Closeable closeable) {
        try {
            if (closeable != null) {
                closeable.close();
            }
        } catch (Exception ignore) {
        }
    }

    private void postStart(final OnDownloadListener listener, final long total) {
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                listener.onStart(total);
            }
        });
    }

    private void postProgress(final OnDownloadListener listener, final long current,
                              final long total, final int percent) {
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                listener.onProgress(current, total, percent);
            }
        });
    }

    private void postComplete(final OnDownloadListener listener, final File file) {
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                listener.onComplete(file);
            }
        });
    }

    private void postFail(final OnDownloadListener listener, final Exception e) {
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                listener.onFail(e);
            }
        });
    }

    private void postCancel(final OnDownloadListener listener) {
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                listener.onCancel();
            }
        });
    }
}
