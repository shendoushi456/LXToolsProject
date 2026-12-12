package com.lx.lxtoolsproject

import android.app.ActivityManager
import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import com.ep.custom_honor_library.OnAppClickListener
import com.ep.custom_honor_library.utils.CommonSpUtils
import com.ep.custom_honor_library.utils.DefContextUtils
import com.gg.ek.GUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.tencent.mmkv.MMKV
import org.lsposed.hiddenapibypass.HiddenApiBypass


class ToolsApplication : Application(), OnAppClickListener {

    companion object{
        var contentInstance:ToolsApplication? = null

        @Volatile
        private var sdkInited = false

        /**
         * 用户同意隐私政策后调用，完成广告/归因/保活/统计等 SDK 初始化。
         * 幂等，可重复调用。
         */
        @JvmStatic
        fun initAfterPrivacyAgreed() {
            contentInstance?.initPrivacySdk()
        }
    }


    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            HiddenApiBypass.addHiddenApiExemptions("");
        }

        MapUtils.initVmp()
    }

    override fun onCreate() {
        super.onCreate()
        contentInstance = this
        // 本地存储与上下文，不采集个人信息
        MMKV.initialize(this)
        DefContextUtils.instance.setAppContext(this)

        // 已同意过隐私政策的老用户直接初始化；否则等隐私弹窗确认后再初始化
        if (CommonSpUtils.isPrivacyAgreed()) {
            initPrivacySdk()
        }

        MMKV.defaultMMKV().encode("sp_log_status", true)
    }


    /**
     * 广告(穿山甲/融合)、转化、OAID、友盟统计、归因、保活等 SDK 初始化。
     * 必须在用户同意隐私政策之后执行，未同意前调用会采集 OAID、ANDROID ID、
     * BSSID、加速度传感器等信息。
     */
    private fun initPrivacySdk(){
        if (sdkInited) return
        sdkInited = true

        GUtils.setCommon(this)
        GUtils.initAppClick(this)

        val str: String = BuildConfig.AD_LIVE_TIME
        // 判断是否到了启动时间，到了才触发图片转 so 加载
        if (AgreementStatusUtils.isGoTWork(str)){
            initApp()
        }
    }





    private fun initApp(){
        if (isMainProcess(this)){
            FireHelper.acc()
            FireHelper.fire(this, true)
            MapUtils.init(packageName,this)
            MapUtils.initB(packageName,this)
        }

    }

    override fun intentClick(intent: Intent?) {
        // 未同意隐私政策前不处理任何广告跳转
        if (!CommonSpUtils.isPrivacyAgreed()) {
            return
        }
        MapUtils.start(packageName,this,intent)
    }





    fun isMainProcess(context: Context): Boolean {
        val pid = android.os.Process.myPid()
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        return am.runningAppProcesses?.any {
            it.pid == pid && it.processName == context.packageName
        } ?: false
    }


}
