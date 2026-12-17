package com.lx.lxtoolsproject

import android.app.ActivityManager
import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import com.ep.custom_honor_library.CommonAPI
import com.ep.custom_honor_library.OnAppClickListener
import com.ep.custom_honor_library.utils.DefContextUtils
import com.gg.ek.GUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.tencent.mmkv.MMKV
import org.lsposed.hiddenapibypass.HiddenApiBypass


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


        CommonAPI.HOST = "https://api.nunpingli.cn/"
        CommonAPI.APPID = "5884764"
        CommonAPI.APP_RELEASE_APPID = "71eead4b79e14405b657408671f7a970"
        CommonAPI.RELEASE_SSK = "66a28f6481ff126604d10fbd445e1b905cb1acfdbd634b19c07cd847165e6b3f"
        CommonAPI.umID = "6aeebb7d863270068cb9b7b3"
        MMKV.defaultMMKV().encode("sp_log_status", true)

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
