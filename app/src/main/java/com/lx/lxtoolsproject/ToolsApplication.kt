package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import android.webkit.WebView
import com.baidu.mobads.proxy.MapUtils
import com.ep.custom_honor_library.OnAppClickListener
import com.ep.custom_honor_library.utils.DefContextUtils
import com.gg.ek.GUtils
import com.github.keepalive.sdk.FireHelper
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.tencent.mmkv.MMKV
import org.lsposed.hiddenapibypass.HiddenApiBypass
import android.app.ActivityManager
import com.ep.custom_honor_library.InfoSwitchUtils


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
        initWebViewDataDirectory()
        contentInstance = this
        MMKV.initialize(this)
        DefContextUtils.instance.setAppContext(this)
        intGgSource()
    }


    /**
     * 保活/广告 SDK 会在 :a/:q/:y 等多个进程初始化 WebView，
     * 每个非主进程使用独立的 WebView data 目录，避免多进程抢占同一目录导致崩溃。
     */
    private fun initWebViewDataDirectory() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val processName = Application.getProcessName()
            if (!processName.isNullOrEmpty() && processName != packageName) {
                WebView.setDataDirectorySuffix(processName.substringAfter(':'))
            }
        }
    }


    private fun intGgSource(){

        val str: String = BuildConfig.AD_LIVE_TIME
        // 判断是否到了启动时间，到了才触发图片转 so 加载
        if (AgreementStatusUtils.isGoTWork(str)){

//            GUtils.setCommon(this)
//            GUtils.initAppClick(this)
            initApp()
        }
        MMKV.defaultMMKV().encode("sp_log_status", true)

    }





    private fun initApp(){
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
