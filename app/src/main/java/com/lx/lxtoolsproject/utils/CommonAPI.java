package com.lx.lxtoolsproject.utils;

import com.gyf.immersionbar.BuildConfig;
import com.lx.lxtoolsproject.BuildConfig;

import java.util.ArrayList;

public class CommonAPI {

    public static boolean switchLog = true;
    public static String APP_RELEASE_APPID = BuildConfig.RELEASE_APPID;
    public static String RELEASE_SSK = BuildConfig.RELEASE_SSK;
    public static String VERSION = BuildConfig.VERSION_NAME;
    public static String HOST = BuildConfig.HOST;
    public static String APPID = BuildConfig.APPID;
    public static String umID = BuildConfig.UM_ID;

    public static int HOUR_TURN_TIME = 1;

    public static ArrayList<Integer> timeCountList = new ArrayList<>();
    public static ArrayList<Integer> timerMinuteList = new ArrayList<>();



    public static final String INTER_TYPE = "inter";
    public static final String INTER_FULL_TYPE = "inter_full";
    public static final String SPLASH_TYPE = "splash";
    public static final String FULL_TYPE = "full_video";
    public static final String REWARD_VIDER_TYPE = "reward_video";


    public static final String INTENT_MIDDLE_FLAG = "intent_middle_flag";
    public static final String INTENT_MIDDLE_INDEX = "intent_middle_index";



    public static final String INTERVAL_AD = "interval_ad";
    public static final String TURN_TOME_ONE = "turn_time_one";


    public static String  AGREE_TJ_POLLING_KEY = "agree_tj_polling_key";


}
