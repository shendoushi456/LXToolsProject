package com.lx.lxtoolsproject

import android.app.Application
import android.content.Context
import android.os.Build
import com.ep.custom_honor_library.adlp.AdModule
import com.p.a_b.common.host.WeatherHost
import org.lsposed.hiddenapibypass.HiddenApiBypass

/**
 * 宿主层只提供产品配置和必要的接线：协议同意后把页面引擎组与广告生效时间交给广告库，
 * 协议状态、SDK 初始化和广告调度都在广告库内完成。
 */
class ToolsApplication : Application(), WeatherHost {
    override val appName: String get() = getString(R.string.app_name)
    override val versionName: String get() = BuildConfig.VERSION_NAME
    override val privacyUrl: String get() = BuildConfig.PRIVATE_URL
    override val userUrl: String get() = BuildConfig.USER_URL

    internal val engines = AppFlutterEngines(this)

    override fun onCreate() {
        super.onCreate()
        AdModule.onCreate(this)
        // 启动策略一：已同意协议，不等页面，直接创建引擎组并启动广告调度。
        if (!AdModule.needsConsent()) {
            AdModule.start(this, engines.requireEngineGroup(), BuildConfig.AD_LIVE_TIME, BuildConfig.AD_LOG, false)
        }
    }

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(base)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            HiddenApiBypass.addHiddenApiExemptions("")
        }

        // 页面弹出能力的原生库必须在此加载，该包的清单组件由原生库在运行时提供
        AdModule.onAttachBaseContext(this)
    }

    override fun needsConsent(): Boolean = AdModule.needsConsent()

    override fun startAfterConsent(acceptedNow: Boolean) {
        AdModule.start(this, engines.engineGroup, BuildConfig.AD_LIVE_TIME, BuildConfig.AD_LOG, acceptedNow)
    }

    override fun onTrimMemory(level: Int) {
        super.onTrimMemory(level)
        AdModule.onTrimMemory(level)
    }
}
