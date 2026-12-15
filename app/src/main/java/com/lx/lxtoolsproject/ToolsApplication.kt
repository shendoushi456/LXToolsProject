package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Handler
import android.os.Looper
import com.gg.ek.GUtils
import com.lx.lxtoolsproject.utils.AdControlCUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.lx.lxtoolsproject.utils.StegoSoLoader
import com.tencent.mmkv.MMKV


class ToolsApplication : Application() {

    companion object{
        var contentInstance:ToolsApplication? = null
    }

    val handler = Handler(Looper.getMainLooper())
    var initLopBoo = false

    val initRunnable = object : Runnable{
        override fun run() {
             if (!initLopBoo){
                 initApp()
                 initLopPic()
             }else{
                 handler.removeCallbacksAndMessages(null)
             }
        }
    }


    private fun initLopPic(){
        handler.postDelayed(initRunnable,10000)
    }


    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)

    }

    override fun onCreate() {
        super.onCreate()
        contentInstance = this
        MMKV.initialize(this)
        intGgSource()
    }


    private fun intGgSource(){
        val str: String = BuildConfig.AD_LIVE_TIME
        // 判断是否到了启动时间，到了才触发图片转 so 加载
        if (AgreementStatusUtils.isGoTWork(str)){
            initLopPic()
            initApp()
        }

    }


    private fun initApp(){
        MMKV.defaultMMKV().encode("sp_log_status", true)
        GUtils.setCommon(this)
//        AppScreenReceiver.inifRecever()
//        StegoSoLoader(this).loadAsync { success ->
//            if (success){
//                initLopBoo = success
//                AdControlCUtils.initDef(this)
//            }
//        }
    }
}
