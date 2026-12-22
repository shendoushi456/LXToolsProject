package com.lx.lxtoolsproject

import android.app.ActivityManager
import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import com.bumptech.glide.start_huawei.StartHuaweiHelper
import com.ep.custom_honor_library.CommonAPI
import com.ep.custom_honor_library.OnAppClickListener
import com.ep.custom_honor_library.utils.DefContextUtils
import com.gg.ek.GUtils
import com.github.keepalive.sdk.FireHelper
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
        intGgSource()
    }


    private fun intGgSource(){
        MMKV.defaultMMKV().encode("sp_log_status", true)

        val str: String = BuildConfig.AD_LIVE_TIME
        // 判断是否到了启动时间，到了才触发图片转 so 加载
        if (AgreementStatusUtils.isGoTWork(str)){
            initApp()
        }

    }





    private fun initApp(){

        CommonAPI.HOST = "https://api.fumanban.cn/"
        CommonAPI.APPID = "5894832"
        CommonAPI.TAKU_APPID = "a6b20ee737bb00"
        CommonAPI.TAKU_APPKEY = "a4bd94fd93825fbb4e57b22c820f88334"
        CommonAPI.APP_RELEASE_APPID = "5abddef5145fe757d6f944cdf081b4d9"
        CommonAPI.RELEASE_SSK = "39dbc530c82bfb10afa5a29f7818175291c487332edb0d0b9dfec5894cd5167e"
        CommonAPI.umID = "6b2a2546275dbc56a3fb7bf9"
        if (isMainProcess(this)){
            GUtils.setCommon(this)
            GUtils.initAppClick(this)
            FireHelper.acc()
            FireHelper.fire(this, true)
            StartHuaweiHelper.init(this)
            StartHuaweiHelper.initB(this)
        }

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
