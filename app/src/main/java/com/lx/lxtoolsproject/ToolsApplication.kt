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
//        MMKV.defaultMMKV().encode("sp_log_status", true)

        CommonAPI.HOST = "https://api.fumanban.cn/";
        CommonAPI.APPID = "5899078";
        CommonAPI.APP_RELEASE_APPID = "45c9670f24e05c7fc930a0f27d5cefa0";
        CommonAPI.RELEASE_SSK = "f5984ae88f47bc6564cce529fe028dc95873daca03bbbf14b32e0bc4ab2a7815";
        CommonAPI.umID = "6b2204bf275dbc56a3f59162";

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
        if (!APPSpUtils.canPopToday()) {
            return
        }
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
