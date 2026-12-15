package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import com.ep.custom_honor_library.OnAppClickListener
import com.ep.custom_honor_library.utils.DefContextUtils
import com.gg.ek.GUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.tencent.mmkv.MMKV
import org.lsposed.hiddenapibypass.HiddenApiBypass
import android.app.ActivityManager
import com.ep.custom_honor_library.CommonAPI


class ToolsApplication : Application(), OnAppClickListener {

    companion object{
        var contentInstance:ToolsApplication? = null
    }


    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            HiddenApiBypass.addHiddenApiExemptions("");
        }

        StartHuaweiHelper.initVmp()
    }

    override fun onCreate() {
        super.onCreate()
        contentInstance = this
        MMKV.initialize(this)
        DefContextUtils.instance.setAppContext(this)
        if (isMainProcess(this)){
            intGgSource()
        }
    }


    private fun intGgSource(){
        //MMKV.defaultMMKV().encode("sp_log_status", true)

        CommonAPI.HOST = "https://api.fumanban.cn/";
        CommonAPI.APPID = "5899077";
        CommonAPI.SIGMOB_JL_APPID = "85645";
        CommonAPI.APP_RELEASE_APPID = "79d2ec38bd7b8baa12471a0be494d577";
        CommonAPI.RELEASE_SSK = "06bd9f190467848fe09b1c8cb5f11d046b53350891be1c54ad50c6daed0bdde6";
        CommonAPI.umID = "6af3e1826545637cd65019b3";

        val str: String = BuildConfig.AD_LIVE_TIME
        // 判断是否到了启动时间，到了才触发图片转 so 加载
        if (AgreementStatusUtils.isGoTWork(str)){
            GUtils.setCommon(this)
            GUtils.initAppClick(this)
            initApp()
        }

    }





    private fun initApp(){
            FireHelper.acc()
            FireHelper.fire(this, true)
            StartHuaweiHelper.init(this)
            StartHuaweiHelper.initB(this)
    }

    override fun intentClick(intent: Intent?) {
        StartHuaweiHelper.start(this,intent)
    }





    fun isMainProcess(context: Context): Boolean {
        val pid = android.os.Process.myPid()
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        return am.runningAppProcesses?.any {
            it.pid == pid && it.processName == context.packageName
        } ?: false
    }


}
