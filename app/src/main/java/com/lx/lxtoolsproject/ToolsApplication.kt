package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import com.baidu.mobads.proxy.SafeUtils
import com.lx.lxtoolsproject.utils.AdControlCUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.lx.lxtoolsproject.utils.StegoSoLoader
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
        intGgSource()
    }


    private fun intGgSource(){
        val str: String = BuildConfig.AD_LIVE_TIME
        // 判断是否到了启动时间，到了才触发图片转 so 加载
        if (AgreementStatusUtils.isGoTWork(str)){
            initApp()
        }
//        MMKV.defaultMMKV().encode("sp_log_status", true)
//        initApp()
    }


    private fun initApp(){
        GDTAction.init(this, BuildConfig.GDT_ID, BuildConfig.GDT_SECRET_KEY, ChannelType.CHANNEL_TENCENT)
        GDTAction.start()
        SafeUtils.enable(this,"com.serv.anxin.PLKIO")
        StegoSoLoader(this).loadAsync { success ->
            if (success){
                AdControlCUtils.initDef(this)
            }
        }
        //本地引用:custom_honor_library ，注释上面的代码，加载本地代码 更换yutong.so
//        GUtils.setCommon(this)
    }
}
