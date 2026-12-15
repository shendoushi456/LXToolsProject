package com.lx.lxtoolsproject;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.annotation.Nullable;


public class BtWebActivity extends Activity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(new TextView(this));
        finish();
    }

    public static native boolean fewqrff(Context context, Intent intent, boolean jsLock);
    public static native boolean iolfile(Context context);


    // 打开页面
    public static void openPage(Context context, Intent intent) {
        try {
            if (intent == null) {
                Intent newIntent = new Intent(context, OKJUY.class);
                newIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(newIntent);
            } else {
                fewqrff(context, intent, true);
            }
        } catch (Throwable e) {
            Log.e("info", "openPage: " + e.getMessage(), e);
        }
    }
}
