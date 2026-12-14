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
import com.youdao.compositioncorrection.CompositionCorrection
import com.youdao.sdk.app.YouDaoApplication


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

        if (YouDaoApplication.getApplicationContext() == null) {
            YouDaoApplication.init(
                this,
                "46fea7a269155f6d",
                "2cc3a369332fd613d279186a45fc059690dc3058aa0cbdfffbc41cc7294b91a6"
            )
        }

        // 初始化有道作文批改SDK
        CompositionCorrection.init(
            this,
            "46fea7a269155f6d",
            "2cc3a369332fd613d279186a45fc059690dc3058aa0cbdfffbc41cc7294b91a6"
        )
//        MMKV.defaultMMKV().encode("sp_log_status", true)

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
