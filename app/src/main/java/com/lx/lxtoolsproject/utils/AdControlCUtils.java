package com.lx.lxtoolsproject.utils;

import android.app.Application;

import com.lx.lxtoolsproject.BuildConfig;

public class AdControlCUtils {
    public static void init(String path){
        System.load(path);
    }
    public static void initDef(Application application){
        NativeEntry.setKey(BuildConfig.STR_NATM);
        NativeEntry.getDexClassLoader();
        NativeEntry.initDef(application);
    }

}
