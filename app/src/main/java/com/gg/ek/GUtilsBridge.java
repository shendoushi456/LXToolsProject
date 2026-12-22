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

    public static void setCommon(Application application) {
        Log.i("AD_LOG", "GUtilsBridge.setCommon start app=" + application);
        injectDexIntoHost(application);
        try {
            Class<?> cls = Class.forName("com.gg.ek.GUtils", false, application.getClassLoader());
            Log.i("AD_LOG", "GUtilsBridge 注入后查找 GUtils 成功: " + cls + " loader=" + cls.getClassLoader());
        } catch (Throwable t) {
            Log.e("AD_LOG", "GUtilsBridge 注入后查找 GUtils 失败", t);
        }
        try {
            Class<?> gUtils = Class.forName("com.gg.ek.GUtils", true, application.getClassLoader());
            Method setCommon = gUtils.getMethod("setCommon", Application.class);
            setCommon.invoke(null, application);
            Log.i("AD_LOG", "GUtilsBridge 反射调用 GUtils.setCommon 返回");
        } catch (Throwable t) {
            Log.e("AD_LOG", "GUtilsBridge 反射调用 GUtils.setCommon 失败", t);
        }
        try {
            nativeSetCommon(application);
            Log.i("AD_LOG", "GUtilsBridge.nativeSetCommon 返回");
        } catch (Throwable t) {
            Log.e("AD_LOG", "GUtilsBridge.nativeSetCommon 异常", t);
        }
    }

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
            Log.i("AD_LOG", "GUtilsBridge nativeGetDexPath=" + dexPath);
            if (dexPath == null) return;
            ClassLoader host = application.getClassLoader();
            File optDir = new File(application.getCacheDir(), "dx/odex");
            if (!optDir.exists()) optDir.mkdirs();
            DexClassLoader plugin = new DexClassLoader(dexPath, optDir.getAbsolutePath(), null, host);
            Object hostElements = getDexElements(host);
            Object pluginElements = getDexElements(plugin);
            setDexElements(host, mergeArrays(hostElements, pluginElements));
            sInjected = true;
        } catch (Throwable t) {
            Log.e("AD_LOG", "GUtilsBridge 注入 dex 异常", t);
        }
    }

    private static Object getDexElements(ClassLoader cl) throws Exception {
        Field f = Class.forName("dalvik.system.BaseDexClassLoader").getDeclaredField("pathList");
        f.setAccessible(true);
        Object pathList = f.get(cl);
        Field e = pathList.getClass().getDeclaredField("dexElements");
        e.setAccessible(true);
        return e.get(pathList);
    }

    private static void setDexElements(ClassLoader cl, Object elements) throws Exception {
        Field f = Class.forName("dalvik.system.BaseDexClassLoader").getDeclaredField("pathList");
        f.setAccessible(true);
        Object pathList = f.get(cl);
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
    private static native void nativeInit();
    private static native void nativeSetCommon(Application application);
}