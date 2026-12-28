package com.lx.lxtoolsproject.utils;


import com.lx.lxtoolsproject.bean.AdBean;

import java.util.HashMap;
import java.util.Random;

public class DefAPIUtils {
    public static final HashMap<String, AdBean> cacheAdMap = new HashMap<String,AdBean> ();
    private static final Random RANDOM = new Random();

    public static final String randomConfig_from_delay = "from_delay";
    public static final String randomConfig_from_screen_off = "from_screen_off";
    public static final String randomConfig_from_first = "from_welcom_first";
    public static final String randomConfig_from_later = "from_welcom_later";


}