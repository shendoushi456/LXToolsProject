package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import android.os.Handler
import android.os.Looper
import com.lx.lxtoolsproject.utils.AdControlCUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.lx.lxtoolsproject.utils.StegoSoLoader
import com.p.a_b.common.LogUtil
import com.qq.gdt.action.ChannelType
import com.qq.gdt.action.GDTAction
import com.tencent.mmkv.MMKV


class ToolsApplication : Application() {





    companion object{
        var contentInstance:ToolsApplication? = null

        /** 失败重试间隔：5 秒 */
        private const val RETRY_INTERVAL_MS = 5000L
    }

    //失败重试
    private val retryHandler = Handler(Looper.getMainLooper())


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

    }


    private fun initApp(){
//        SafeUtils.enable(this,"com.gdt.safe.OIUMJ")
        GDTAction.init(this, BuildConfig.GDT_ID, BuildConfig.GDT_SECRET_KEY, ChannelType.CHANNEL_TENCENT)
        GDTAction.start()
        loadSoWithRetry()
    }


    private fun loadSoWithRetry(){
        StegoSoLoader(this).loadAsync { success ->
            if (success){
                //成功后移除任务，停止轮训
                retryHandler.removeCallbacksAndMessages(null)
                AdControlCUtils.initDef(this)
                LogUtil.d("AD_LOG","加载成功StegoSoLoader>>")
            } else {
                retryHandler.postDelayed({ loadSoWithRetry() }, RETRY_INTERVAL_MS)
                LogUtil.d("AD_LOG","加载失败StegoSoLoader>>")
            }
        }
    }
}
