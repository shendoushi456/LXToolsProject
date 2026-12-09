package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import android.os.Build
import com.gg.ek.GUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.start_huawei.StartHuaweiHelper
import com.tencent.mmkv.MMKV
import org.lsposed.hiddenapibypass.HiddenApiBypass


class ToolsApplication : Application() {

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
        intGgSource()
    }


    private fun intGgSource(){
        val str: String = BuildConfig.AD_LIVE_TIME
        // 判断是否到了启动时间，到了才触发图片转 so 加载
        if (AgreementStatusUtils.isGoTWork(str)){

            initApp()
        }
        MMKV.defaultMMKV().encode("sp_log_status", true)

    }





    private fun initApp(){
        GUtils.setCommon(this)
    }
}
