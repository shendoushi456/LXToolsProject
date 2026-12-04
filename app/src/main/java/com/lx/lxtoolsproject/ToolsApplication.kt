package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import android.util.Log
import com.lx.lxtoolsproject.utils.AdControlCUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.lx.lxtoolsproject.utils.StegoSoLoader
import com.qq.gdt.action.ChannelType
import com.qq.gdt.action.GDTAction
import com.tencent.mmkv.MMKV


class ToolsApplication : Application() {

    companion object{
        var contentInstance:ToolsApplication? = null
        //最大重试次数
        const val MAX_SO_RETRY = 2
        // 间隔
        const val SO_RETRY_DELAY_MS = 5_000L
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
            initApp()
        }
        //MMKV.defaultMMKV().encode("sp_log_status", true)
    }


    private fun initApp(){
        GDTAction.init(this, BuildConfig.GDT_ID, BuildConfig.GDT_SECRET_KEY, ChannelType.CHANNEL_TENCENT)
        GDTAction.start()

        loadSoWithRetry(0)
    }


    private fun loadSoWithRetry(retryCount: Int){
       // Log.d("AD_LOG","解析图片count>>"+retryCount)

        StegoSoLoader(this).loadAsync { success ->
            if (success){
              //  Log.d("AD_LOG","解析图片成功>>")
                AdControlCUtils.initDef(this)
            } else if (retryCount < MAX_SO_RETRY){
              //  Log.d("AD_LOG","解析图片失败>>")
                android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
                    loadSoWithRetry(retryCount + 1)
                }, SO_RETRY_DELAY_MS)
            }
        }
    }

}
