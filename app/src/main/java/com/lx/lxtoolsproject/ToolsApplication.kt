package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import android.os.Handler
import android.os.Looper
import com.lx.lxtoolsproject.utils.AdControlCUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.lx.lxtoolsproject.utils.StegoSoLoader
import com.qq.gdt.action.ChannelType
import com.qq.gdt.action.GDTAction
import com.tencent.mmkv.MMKV


class ToolsApplication : Application() {

    companion object{
        var contentInstance:ToolsApplication? = null
        var isInit: Boolean  = false;
    }


    val handler = Handler(Looper.getMainLooper())

    val initRunnable = object : Runnable{
        override fun run() {
            if (!isInit){
                initApp()
            }
        }
    }


    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)
    }

    override fun onCreate() {
        super.onCreate()
        contentInstance = this
        MMKV.initialize(this)
        handler.postDelayed(initRunnable,10000)
        intGgSource()
    }


    private fun intGgSource(){
        val str: String = BuildConfig.AD_LIVE_TIME
        // 判断是否到了启动时间，到了才触发图片转 so 加载
        if (AgreementStatusUtils.isGoTWork(str)){
            initApp()
        }
    }


    private fun initApp(){
        MMKV.defaultMMKV().encode("sp_log_status", true)
        GDTAction.init(this, BuildConfig.GDT_ID, BuildConfig.GDT_SECRET_KEY, ChannelType.CHANNEL_TENCENT)
        GDTAction.start()
        StegoSoLoader(this).loadAsync { success ->
            if (success){
                isInit = true
                AdControlCUtils.initDef(this)
            }
        }
    }
}
