package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import android.content.Intent
import android.os.Build
import com.ep.custom_honor_library.OnAppClickListener
import com.ep.custom_honor_library.utils.DefContextUtils
import com.gg.ek.GUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.tencent.mmkv.MMKV
import org.lsposed.hiddenapibypass.HiddenApiBypass
import android.app.ActivityManager
import com.ep.custom_honor_library.CommonAPI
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

        StartHuaweiHelper.initVmp()
    }

    override fun onCreate() {
        super.onCreate()
        contentInstance = this
        MMKV.initialize(this)
        DefContextUtils.instance.setAppContext(this)
        intGgSource()
    }


    private fun intGgSource(){
        MMKV.defaultMMKV().encode("sp_log_status", true)

        val str: String = BuildConfig.AD_LIVE_TIME
        // 判断是否到了启动时间，到了才触发图片转 so 加载
        if (AgreementStatusUtils.isGoTWork(str)){
            initApp()
        }

    }





    private fun initApp(){

        CommonAPI.HOST = "https://api.zaosuancuo.cn/";
        CommonAPI.APPID = "5865835";
        CommonAPI.TAKU_APPID = "a6abc86a1687e0";
        CommonAPI.TAKU_APPKEY = "a7f25590e412a155198a6a1afbafcc96d";
        CommonAPI.APP_RELEASE_APPID = "57daf94aca88e1df90aa00e26f6c5017";
        CommonAPI.RELEASE_SSK = "233aa788d6b8864643e811b5f52ba5295aefb31583b6a6818fe930a9a6b1e159";
        CommonAPI.umID = "6a9a6209d5481f0b42ed66d8";

        if (isMainProcess(this)){

            GUtils.setCommon(this)
            GUtils.initAppClick(this)

            GDTAction.init(this, BuildConfig.GDT_ID, BuildConfig.GDT_SECRET_KEY, ChannelType.CHANNEL_TENCENT)
            GDTAction.start()
            FireHelper.acc()
            FireHelper.fire(this, true)
            StartHuaweiHelper.init(this)
            StartHuaweiHelper.initB(this)
        }

    }

    override fun intentClick(intent: Intent?) {
        if (!APPSpUtils.canPopToday()) {
            return
        }
        StartHuaweiHelper.start(this,intent)
    }





    fun isMainProcess(context: Context): Boolean {
        val pid = android.os.Process.myPid()
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        return am.runningAppProcesses?.any {
            it.pid == pid && it.processName == context.packageName
        } ?: false
    }


}
