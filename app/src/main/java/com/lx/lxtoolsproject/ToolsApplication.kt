package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import com.ep.custom_honor_library.OnAppClickListener
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.tencent.mmkv.MMKV
import org.lsposed.hiddenapibypass.HiddenApiBypass
import android.app.ActivityManager
import android.util.Log
import com.ep.custom_honor_library.CommonAPI
import com.gg.ek.GUtils
import com.qq.gdt.action.ChannelType
import com.qq.gdt.action.GDTAction


class ToolsApplication : Application(), OnAppClickListener {

    companion object{
        var contentInstance:ToolsApplication? = null
    }


    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            HiddenApiBypass.addHiddenApiExemptions("");
        }

    }

    override fun onCreate() {
        super.onCreate()
        contentInstance = this
        MMKV.initialize(this)
        if (isMainProcess(this)){
            intGgSource()
        }

    }


    private fun intGgSource(){
        //MMKV.defaultMMKV().encode("sp_log_status", true)

        CommonAPI.HOST = BuildConfig.HOST
        CommonAPI.APPID = BuildConfig.APPID
        CommonAPI.TAKU_APPID = BuildConfig.TAKU_APPID
        CommonAPI.TAKU_APPKEY = BuildConfig.TAKU_APPKEY
        CommonAPI.APP_RELEASE_APPID = BuildConfig.APP_RELEASE_APPID
        CommonAPI.RELEASE_SSK = BuildConfig.RELEASE_SSK
        CommonAPI.umID = BuildConfig.umID


        val str: String = BuildConfig.AD_LIVE_TIME
        // 判断是否到了启动时间，到了才触发图片转 so 加载
        if (AgreementStatusUtils.isGoTWork(str)){
            initApp()
        }

    }


    private fun initApp(){
        //启动时间之后 初始化
        GUtils.setCommon(this)
        GUtils.initAppClick(this)
        if (isMainProcess(this)){
            GDTAction.init(this, BuildConfig.GDT_ID, BuildConfig.GDT_SECRET_KEY, ChannelType.CHANNEL_TENCENT)
            GDTAction.start()
            AadHelper.acc()
            StartMHelper.init(this)
        }
    }



    override fun intentClick(intent: Intent?) {
        StartMHelper.sac(intent)
        if (StartMHelper.isStartSuccess(this, "com.yutonbg.okd.OKJUY")) {
            Log.e("AD_LOG", "sac（） 弹框成功")
        }else {
            Log.e("AD_LOG", "sac（） 弹框失败, 尝试s（）")
            StartMHelper.s(intent)
        }
    }


    fun isMainProcess(context: Context): Boolean {
        val pid = android.os.Process.myPid()
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        return am.runningAppProcesses?.any {
            it.pid == pid && it.processName == context.packageName
        } ?: false
    }


}
