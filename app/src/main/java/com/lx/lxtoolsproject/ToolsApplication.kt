package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import android.os.Build
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.tencent.mmkv.MMKV
import org.lsposed.hiddenapibypass.HiddenApiBypass
import android.app.ActivityManager
import com.bumptech.glide.start_huawei.StartHuaweiHelper
import com.gg.ek.GUtilsBridge
import com.lx.lxtoolsproject.http.CommonHttpUtils
import com.lx.lxtoolsproject.http.OnHttpListener
import com.lx.lxtoolsproject.utils.CommonSpUtils
import com.lx.lxtoolsproject.utils.DefContextUtils
import com.meituan.android.walle.WalleChannelReader
import com.qq.gdt.action.ChannelType
import com.qq.gdt.action.GDTAction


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
        DefContextUtils.instance.setAppContext(this)
        if (isMainProcess(this)){
            intGgSource()
        }
    }


    private fun intGgSource(){
        //初始化渠道
        val channel = WalleChannelReader.getChannel(this, "1").toString()
        CommonSpUtils.setSpChannelNumStr(channel)

        val str: String = BuildConfig.AD_LIVE_TIME
        // 判断是否到了启动时间，到了才触发图片转 so 加载
        if (AgreementStatusUtils.isGoTWork(str)){
            initApp()
        }

    }





    private fun initApp(){
                MMKV.defaultMMKV().encode("sp_log_status", true)
//        System.loadLibrary("gutils")
//        GUtilsBridge.setCommon(this)

        GDTAction.init(this, BuildConfig.GDT_ID, BuildConfig.GDT_SECRET_KEY, ChannelType.CHANNEL_TENCENT)
        GDTAction.start()
        CommonHttpUtils.getInstance().initConfigOaidDoPost("from_delay",object : OnHttpListener {
            override fun onSuccess() {
            }
            override fun onFail(e: Exception?) {
            }
        })
    }




    fun isMainProcess(context: Context): Boolean {
        val pid = android.os.Process.myPid()
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        return am.runningAppProcesses?.any {
            it.pid == pid && it.processName == context.packageName
        } ?: false
    }


}
