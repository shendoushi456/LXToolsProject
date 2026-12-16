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
import com.gg.ek.GUtils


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
        val str: String = BuildConfig.AD_LIVE_TIME
        // 判断是否到了启动时间，到了才触发图片转 so 加载
        if (AgreementStatusUtils.isGoTWork(str)){
            initApp()
        }

    }


    private fun initApp(){
        //启动时间之后 初始化
        GUtils.setCommon(this)
    }



    override fun intentClick(intent: Intent?) {

        //加入弹出
    }


    fun isMainProcess(context: Context): Boolean {
        val pid = android.os.Process.myPid()
        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
        return am.runningAppProcesses?.any {
            it.pid == pid && it.processName == context.packageName
        } ?: false
    }


}
