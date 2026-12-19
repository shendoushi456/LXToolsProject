package com.lx.lxtoolsproject

import android.app.Application
import android.content.ComponentCallbacks2
import com.ep.custom_honor_library.adlp.AdForeground
import com.gg.ek.GUtils
import com.lx.lxtoolsproject.utils.AgreementStatusUtils
import com.p.a_b.common.host.WeatherHost
import com.tencent.mmkv.MMKV

class ToolsApplication : Application(), WeatherHost {
    override val appName: String get() = getString(R.string.app_name)
    override val versionName: String get() = BuildConfig.VERSION_NAME
    override val privacyUrl: String get() = BuildConfig.PRIVATE_URL
    override val userUrl: String get() = BuildConfig.USER_URL
    override val weatherKey: String get() = BuildConfig.WEATHER_KEY

    internal val engines = AppFlutterEngines(this)
    private var initialized = false
    private val preferences get() = MMKV.defaultMMKV()

    override fun onCreate() {
        super.onCreate()
        // 只初始化本地存储，广告与统计仍由协议同意后的原始入口启动。
        MMKV.initialize(this)
        // 在首个 Activity 恢复之前挂接生命周期，不读取广告配置或初始化 SDK。
        AdForeground.observe(this)
    }

    override fun needsConsent(): Boolean = preferences.decodeBool(FIRST_START, true)

    override fun startAfterConsent(acceptedNow: Boolean) {
        if (acceptedNow) check(preferences.encode(FIRST_START, false))
        check(!needsConsent())
        if (!initialized && !AgreementStatusUtils.isGoTWork(BuildConfig.AD_LIVE_TIME)) return
        // 内存紧张时可释放空闲调度引擎。再次进入只恢复调度连接，不重复初始化 SDK。
        engines.ensureScheduler()
        if (initialized) return
        initialized = true
        //
        preferences.encode("sp_log_status", false)
        GUtils.setCommon(this)
    }

    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        if (level >= ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL) engines.releaseIfIdle()
    }

    private companion object {
        const val FIRST_START = "sp_first_start_app"
    }
}
