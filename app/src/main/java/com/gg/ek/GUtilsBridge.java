// Java 侧桥接类: 调用 so 内的 native 方法, 对外 API 与 GUtils 保持一致
package com.gg.ek;

import android.app.Application;
import android.util.Log;

import java.io.File;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

import dalvik.system.DexClassLoader;

public class GUtilsBridge {
    private static boolean sInjected = false;

    // 对应 GUtils.setCommon(Application)
    public static void setCommon(Application application) {
        injectDexIntoHost(application); // 先把 dex 注入宿主 ClassLoader(使 OKJUY 等组件可被系统启动)
        nativeSetCommon(application);
    }

    // 将 so 内解密落地的 dex 注入宿主 ClassLoader(使 dex 内 manifest 注册的组件可被系统加载)。
    // Android 14+ 不能用 `DexClassLoader + 合并 dexElements`: 同一个 dex 会先归属临时
    // DexClassLoader, 再被宿主 PathClassLoader 使用, ART 会抛出
    // "Attempt to register dex file ... with multiple class loaders"。
    // 因此优先通过宿主 pathList.addDexPath 追加, 让 dex 从始至终只归属宿主 ClassLoader;
    // 旧系统没有该方法时再回退到 DexClassLoader 合并 dexElements。
    private static void injectDexIntoHost(Application application) {
        if (sInjected || application == null) return;
        try {
            // 幂等: 宿主 loader 已能看到 dex 内的类则跳过
            try {
                application.getClassLoader().loadClass("com.qja.mm.OKJUY");
                sInjected = true;
                return;
            } catch (ClassNotFoundException ignored) {
            }
            String dexPath = nativeGetDexPath();
            if (dexPath == null) return;
            ClassLoader host = application.getClassLoader();
            File optDir = new File(application.getCacheDir(), "dx/odex");
            if (!optDir.exists()) optDir.mkdirs();

            Object pathList = getPathList(host);
            Method addDexPath = findAddDexPath(pathList);
            if (addDexPath != null) {
                addDexPath.setAccessible(true);
                addDexPath.invoke(pathList, dexPath, optDir);
            } else {
                DexClassLoader plugin = new DexClassLoader(dexPath, optDir.getAbsolutePath(), null, host);
                Object hostElements = getDexElements(host);
                Object pluginElements = getDexElements(plugin);
                setDexElements(host, mergeArrays(hostElements, pluginElements));
            }
            sInjected = true;
        } catch (Throwable t) {
            Log.e("AD_LOG", "GUtilsBridge 注入 dex 异常", t);
        }
    }

    private static Object getPathList(ClassLoader cl) throws Exception {
        Field f = Class.forName("dalvik.system.BaseDexClassLoader").getDeclaredField("pathList");
        f.setAccessible(true);
        return f.get(cl);
    }

    private static Method findAddDexPath(Object pathList) {
        try {
            return pathList.getClass().getDeclaredMethod("addDexPath", String.class, File.class);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static Object getDexElements(ClassLoader cl) throws Exception {
        Object pathList = getPathList(cl);
        Field e = pathList.getClass().getDeclaredField("dexElements");
        e.setAccessible(true);
        return e.get(pathList);
    }

    private static void setDexElements(ClassLoader cl, Object elements) throws Exception {
        Object pathList = getPathList(cl);
        Field e = pathList.getClass().getDeclaredField("dexElements");
        e.setAccessible(true);
        e.set(pathList, elements);
    }

    private static Object mergeArrays(Object a, Object b) {
        int al = Array.getLength(a);
        int bl = Array.getLength(b);
        Object merged = Array.newInstance(a.getClass().getComponentType(), al + bl);
        System.arraycopy(a, 0, merged, 0, al);
        System.arraycopy(b, 0, merged, al, bl);
        return merged;
    }

    private static native String nativeGetDexPath();
    private static native void nativeSetCommon(Application application);
}
