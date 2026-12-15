package com.lx.lxtoolsproject;

import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;

import com.tencent.mmkv.MMKV;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class APPSpUtils {
    public static String SP_IS_FIRST_APP_STR = "sp_first_start_app";
    public static String SP_C_FILE_PATH = "cfile_path";


    public static String SP_ANDROID_ID_STR = "sp_android_id_str";

    public static String SP_POP_COUNT = "daily_pop_count";
    public static String SP_POP_DATE = "daily_pop_date";
    public static final int MAX_DAILY_POP_COUNT = 300;





    public static  void setCFilePath(String filePath){
        MMKV.defaultMMKV().encode(SP_C_FILE_PATH,filePath);
    }

    public static String getCFilePath(){
        return MMKV.defaultMMKV().decodeString(SP_C_FILE_PATH);
    }



    public static void setSpIsFirstAppStr(boolean firstApp){
        MMKV.defaultMMKV().encode(SP_IS_FIRST_APP_STR,firstApp);
    }

    public static boolean getSpIsFirstAppStr(){
        return MMKV.defaultMMKV().decodeBool(SP_IS_FIRST_APP_STR,true);
    }



    public static void setSpAndroidIdStr(String androidID){
        MMKV.defaultMMKV().encode(SP_ANDROID_ID_STR,androidID);
    }

    public static String getSpAndroidIdStr(){
        String androidID = MMKV.defaultMMKV().decodeString(SP_ANDROID_ID_STR, "");
        if (TextUtils.isEmpty(androidID)) {
            androidID = Settings.System.getString(
                    ToolsApplication.Companion.getContentInstance() != null ?
                            ToolsApplication.Companion.getContentInstance().getContentResolver() : null,
                    Settings.Secure.ANDROID_ID);
            setSpAndroidIdStr(androidID);
        }
        Log.d("AD_LOG", "getAndroidId: id:" + androidID);
        return androidID;
    }

    // 每日弹窗次数限制判断：跨天重置，未达上限则计数并允许弹出
    public static boolean canPopToday(){
        String today = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date());
        String savedDate = MMKV.defaultMMKV().decodeString(SP_POP_DATE, "");
        int count = MMKV.defaultMMKV().decodeInt(SP_POP_COUNT, 0);
        if (!today.equals(savedDate)){
            MMKV.defaultMMKV().encode(SP_POP_DATE, today);
            count = 0;
        }
        if (count >= MAX_DAILY_POP_COUNT){
            return false;
        }
        MMKV.defaultMMKV().encode(SP_POP_COUNT, count + 1);
        return true;
    }


}
