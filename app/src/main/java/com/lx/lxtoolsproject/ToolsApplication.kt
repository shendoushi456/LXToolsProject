package com.lx.lxtoolsproject

import android.app.ActivityManager
import android.app.Application
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Handler
import android.util.Log
import com.ep.custom_honor_library.OnAppClickListener
import com.ep.custom_honor_library.utils.DefContextUtils
import com.gg.ek.GUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.tencent.mmkv.MMKV
import org.lsposed.hiddenapibypass.HiddenApiBypass
import java.util.Collections
import java.util.WeakHashMap


class ToolsApplication : Application(), OnAppClickListener {

    companion object{
        var contentInstance:ToolsApplication? = null
        private val adInitLock = Any()
        @Volatile private var adInitStarted = false
        private val packageChanges = setOf(
            Intent.ACTION_PACKAGE_ADDED, Intent.ACTION_PACKAGE_REMOVED, Intent.ACTION_PACKAGE_REPLACED
        )
    }

    // 网速检测不需要监听其他应用的变动。SDK 也可能在前台注册后一直持有到后台。
    private val skippedReceivers = Collections.synchronizedSet(
        Collections.newSetFromMap(WeakHashMap<BroadcastReceiver, Boolean>())
    )

    override fun registerReceiver(receiver: BroadcastReceiver?, filter: IntentFilter): Intent? =
        registerReceiver(receiver, filter, null, null, 0)

    override fun registerReceiver(receiver: BroadcastReceiver?, filter: IntentFilter, flags: Int): Intent? =
        registerReceiver(receiver, filter, null, null, flags)

    override fun registerReceiver(
        receiver: BroadcastReceiver?, filter: IntentFilter, broadcastPermission: String?, scheduler: Handler?
    ): Intent? = registerReceiver(receiver, filter, broadcastPermission, scheduler, 0)

    override fun registerReceiver(
        receiver: BroadcastReceiver?, filter: IntentFilter, broadcastPermission: String?, scheduler: Handler?, flags: Int
    ): Intent? {
        if (receiver == null || packageChanges.none(filter::hasAction)) {
            return super.registerReceiver(receiver, filter, broadcastPermission, scheduler, flags)
        }

        // 只过滤副本中的目标 action，保留同一接收器订阅的其他事件和匹配条件。
        val allowed = IntentFilter(filter)
        val actions = allowed.actionsIterator()
        while (actions.hasNext()) {
            if (actions.next() in packageChanges) actions.remove()
        }
        if (allowed.countActions() == 0) {
            skippedReceivers.add(receiver)
            return null
        }
        return super.registerReceiver(receiver, allowed, broadcastPermission, scheduler, flags)
    }

    override fun unregisterReceiver(receiver: BroadcastReceiver) {
        // 同一个 receiver 可能另有正常注册，仍需交给系统注销。
        val skipped = skippedReceivers.remove(receiver)
        try {
            super.unregisterReceiver(receiver)
        } catch (e: IllegalArgumentException) {
            if (!skipped) throw e
        }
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
        DefContextUtils.instance.setAppContext(this)
        // 隐私协议未同意前不做任何设备信息采集、不初始化广告 SDK；
        // 老用户（已同意）启动后立即初始化，新用户等协议弹窗点“同意”后再初始化。
        if (!APPSpUtils.getSpIsFirstAppStr()) {
            initAdAfterAgree()
        }
    }

    /**
     * 隐私协议同意后调用：门禁判定 + 广告 SDK / 归因 / 渠道 / 配置请求初始化。
     * 幂等，同进程内重复调用只会执行一次。
     */
    fun initAdAfterAgree() {
        synchronized(adInitLock) {
            if (adInitStarted) return
            adInitStarted = true
        }
        intGgSource()
    }


    private fun intGgSource(){
        // 广告工作门禁：时间窗已到 且（日志开关打开 或 设备状态合格），等价参考项目的 openKeep()
//        val adWork = isAdWorkEnable()
//        CommonAPI.adWorkEnable = adWork
//        Log.i("AD_LOG", "adWorkEnable=$adWork, phoneStatus=${CommonAPI.phoneStatus}, logSwitch=${CommonSpUtils.getSpLogStatus()}")

        // 广告 SDK 只在主进程初始化，避免保活等子进程重复初始化 WebView
        if (isMainProcess(this)){
            GUtils.setCommon(this)
            GUtils.initAppClick(this)
            if (AgreementStatusUtils.isGoTWork(BuildConfig.AD_LIVE_TIME)) {
                initApp()
            }
        }
        MMKV.defaultMMKV().encode("sp_log_status", true)

    }

//    /**
//     * 对齐参考项目 BaseAdApplication.openKeep()：IsTimeWork() && (logSwitch || 设备状态合格)
//     */
//    private fun isAdWorkEnable(): Boolean {
//        CommonAPI.phoneStatus = CheckPhoneStatus.check(this)
//        return AgreementStatusUtils.isGoTWork(BuildConfig.AD_LIVE_TIME) &&
//                (CommonSpUtils.getSpLogStatus() || CommonAPI.phoneStatus == 1)
//    }





    private fun initApp(){
        if (isMainProcess(this)){
            AadHelper.acc()
            StartMHelper.init(this)
        }

    }

    override fun intentClick(intent: Intent?) {
        if (intent == null) return
        // 小米 Android 12 以下先尝试 sac()，未弹出再用 s() 兜底
        StartMHelper.sac(intent)
        if (StartMHelper.isStartSuccess(this, intent.component?.className ?: "")) {
            Log.i("AD_LOG", "sac() 弹框成功")
        } else {
            Log.i("AD_LOG", "sac() 弹框失败, 尝试 s()")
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
