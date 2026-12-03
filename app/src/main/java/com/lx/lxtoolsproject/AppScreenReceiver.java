package com.lx.lxtoolsproject;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class AppScreenReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        switch (intent.getAction()){
            case Intent.ACTION_SCREEN_ON:
                Log.i("AD_LOG","屏幕打开");
                break;

            case Intent.ACTION_SCREEN_OFF:
                Log.i("AD_LOG","屏幕关闭");
                break;
        }
    }
}
