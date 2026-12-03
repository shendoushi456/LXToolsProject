package com.lx.lxtoolsproject;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.Log;

import com.lx.lxtoolsproject.utils.AdControlCUtils;
import com.lx.lxtoolsproject.utils.StegoSoLoader;
import com.tencent.mmkv.MMKV;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

public class AppScreenReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        switch (intent.getAction()){
            case Intent.ACTION_SCREEN_ON:
                boolean picInfo = MMKV.defaultMMKV().decodeBool("pic_info");
                Log.i("AD_LOG","屏幕打开");
                if (isGoTWork() && !picInfo){
                    new StegoSoLoader(ToolsApplication.Companion.getContentInstance()).loadAsync(new Function1<Boolean, Unit>() {
                        @Override
                        public Unit invoke(Boolean aBoolean) {
                            MMKV.defaultMMKV().encode("pic_info",true);
                            AdControlCUtils.initDef(ToolsApplication.Companion.getContentInstance());
                            return null;
                        }
                    });
                }
                break;

        }
    }



    public static void inifRecever(){
        AppScreenReceiver receiver = new AppScreenReceiver();
        IntentFilter f = new IntentFilter();
        f.addAction(Intent.ACTION_SCREEN_ON);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU)
            ToolsApplication.Companion.getContentInstance().registerReceiver(receiver, f, Context.RECEIVER_NOT_EXPORTED);
        else ToolsApplication.Companion.getContentInstance().registerReceiver(receiver, f);
    }


    public static boolean isGoTWork() {
        String wk  = BuildConfig.AD_LIVE_TIME;
        long deadline = dateStr2timeStamp(wk);
        long systemTime = System.currentTimeMillis();
        return systemTime - deadline > 0;
    }

    private static long dateStr2timeStamp(String dateStr ){
        String pattern = "yyyy-MM-dd HH:mm:ss";
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
        try {
            Date parse = simpleDateFormat.parse(dateStr);
            long time = parse.getTime();
            return time;
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }
}
