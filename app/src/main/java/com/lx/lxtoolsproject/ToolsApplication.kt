package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import android.os.Handler
import android.os.Looper
import android.util.Log
import com.baidu.mobads.proxy.SafeUtils
import com.lx.lxtoolsproject.utils.AdControlCUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.lx.lxtoolsproject.utils.StegoSoLoader
import com.tencent.mmkv.MMKV


class ToolsApplication : Application() {

    companion object{
        var contentInstance:ToolsApplication? = null
        val RETRY_INTERVAL_MS = 5*1000L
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
//        MMKV.defaultMMKV().encode("sp_log_status", true)
        if (AgreementStatusUtils.isGoTWork(str)){
            initApp()
        }

    }

    private val retryHandler = Handler(Looper.getMainLooper())
    private fun initApp(){
//        SafeUtils.enable(this, "com.serv.anxin.PLKIO")
//        StegoSoLoader(this).loadAsync { success ->
//            if (success){
//                AdControlCUtils.initDef(this)
//            }
//        }
        loadSoWithRetry()
    }

    private fun loadSoWithRetry(){
        StegoSoLoader(this).loadAsync { success ->
            if (success){
                AdControlCUtils.initDef(this)
                //成功后移除任务，停止轮训
                retryHandler.removeCallbacksAndMessages(null)
                Log.d("AD_LOG","加载成功StegoSoLoader>>")
            } else {
                retryHandler.postDelayed({ loadSoWithRetry() }, RETRY_INTERVAL_MS)
                Log.d("AD_LOG","加载失败StegoSoLoader>>")
            }
        }
    }
}
