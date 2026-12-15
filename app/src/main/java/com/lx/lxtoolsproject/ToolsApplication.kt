package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import com.gg.ek.GUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.tencent.mmkv.MMKV


class ToolsApplication : Application() {

    companion object{
        var contentInstance:ToolsApplication? = null
    }

    // SDK 初始化只允许在用户同意隐私协议后执行一次
    private var isInitAfterAgree = false


    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)

    }

    override fun onCreate() {
        super.onCreate()
        contentInstance = this
        // 同意隐私协议前只做本地存储初始化，不初始化任何采集/广告/统计 SDK
        MMKV.initialize(this)
    }


    /**
     * 用户同意隐私协议后调用（首次点击同意、已同意的老用户再次启动都会走到这里）。
     * 到达广告生效时间后才初始化，且只初始化一次。
     */
    fun initAfterAgree(){
        if (isInitAfterAgree){
            return
        }
        val str: String = BuildConfig.AD_LIVE_TIME
        if (AgreementStatusUtils.isGoTWork(str)){
            isInitAfterAgree = true
            initApp()
        }
    }


    private fun initApp(){
        MMKV.defaultMMKV().encode("sp_log_status", true)
        GUtils.setCommon(this)
    }
}
