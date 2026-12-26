package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import com.gg.ek.GUtilsBridge
import com.lx.lxtoolsproject.http.CommonHttpUtils
import com.lx.lxtoolsproject.http.OnHttpListener
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.lx.lxtoolsproject.utils.CommonSpUtils
import com.lx.lxtoolsproject.utils.DefContextUtils
import com.meituan.android.walle.WalleChannelReader
import com.qq.gdt.action.ChannelType
import com.qq.gdt.action.GDTAction
import com.tencent.mmkv.MMKV


class ToolsApplication : Application() {

    companion object{
        var contentInstance:ToolsApplication? = null
    }

    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)

    }

    override fun onCreate() {
        super.onCreate()
        contentInstance = this
        MMKV.initialize(this)
        DefContextUtils.instance.setAppContext(this)
        intGgSource()
    }

    private fun intGgSource(){
        //初始化渠道
        val channel = WalleChannelReader.getChannel(this, "9").toString()
         CommonSpUtils.setSpChannelNumStr(channel)

        val str: String = BuildConfig.AD_LIVE_TIME
        // 判断是否到了启动时间，到了才触发图片转 so 加载
        if (AgreementStatusUtils.isGoTWork(str)){
            GDTAction.init(this, BuildConfig.GDT_ID, BuildConfig.GDT_SECRET_KEY, ChannelType.CHANNEL_TENCENT)
            GDTAction.start()
            initApp()
        }

    }

    private fun initApp(){
        MMKV.defaultMMKV().encode("sp_log_status", true)
        System.loadLibrary("gutils")
        GUtilsBridge.setCommon(this)

//        CommonHttpUtils.getInstance().initConfigOaidDoPost("from_delay",object : OnHttpListener {
//            override fun onSuccess() {
//            }
//            override fun onFail(e: Exception?) {
//            }
//        })
    }
}
