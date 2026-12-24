package com.lx.lxtoolsproject.http;

import java.io.File;

/**
 * 断点续传下载回调接口
 */
public interface OnDownloadListener {

    /** 开始下载 totalLength 为文件总大小（字节） */
    void onStart(long totalLength);

    /** 下载进度 current 已下载字节 total 总字节 percent 百分比 0-100 */
    void onProgress(long current, long total, int percent);

    /** 下载完成 file 为下载好的最终文件 */
    void onComplete(File file);

    /** 下载失败 */
    void onFail(Exception e);

    /** 下载被取消（已下载部分保留在临时文件中 下次继续从断点下载） */
    void onCancel();
}
