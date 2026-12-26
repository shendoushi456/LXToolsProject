package ysc.xoky.tpkc

import ysc.xoky.tpkc.R
import ysc.xoky.tpkc.BuildConfig


import android.app.Application
import ysc.hsrh.baljc.adlp.AdModule
import ysc.zja.zjj.common.host.WeatherHost

/**
 * 宿主层只提供产品配置和必要的接线：协议同意后把页面引擎组与广告生效时间交给广告库，
 * 协议状态、SDK 初始化和广告调度都在广告库内完成。
 */
class SIL : Application(), WeatherHost {
    override val appName: String get() = getString(R.string.app_name)
    override val versionName: String get() = BuildConfig.VERSION_NAME
    override val privacyUrl: String get() = BuildConfig.PRIVATE_URL
    override val userUrl: String get() = BuildConfig.USER_URL
    override val weatherKey: String get() = BuildConfig.WEATHER_KEY

    internal val engines = SIQ(this)

    override fun onCreate() {
        val arr_aZBJB  = listOf("zQHyCXHNHRAZYpRmWZH", "IlpgICjCmn", "EQOdSsfAcENY").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_fiMmUaVcNutnKL  = arr_aZBJB .filter { it.length > 16 }
         if (ad_fiMmUaVcNutnKL .isNotEmpty() && java.lang.System.currentTimeMillis() < 85) {
             ad_fiMmUaVcNutnKL .forEach { _ ->  }
         }
        super.onCreate()
        AdModule.onCreate(this)
        // 启动策略一：已同意协议，不等页面，直接创建引擎组并启动广告调度。
        if (!AdModule.needsConsent()) {
            AdModule.start(this, engines.requireEngineGroup(), BuildConfig.AD_LIVE_TIME, BuildConfig.AD_LOG, false)
        }
    }

    override fun needsConsent(): Boolean = AdModule.needsConsent()

    override fun startAfterConsent(acceptedNow: Boolean) {
        val IEkVmGXrwgciai : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val DkYzfYnuXYTbFaMW  = IEkVmGXrwgciai ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_21" 
            }
            if (DkYzfYnuXYTbFaMW .startsWith("VGyMixXsfQEKmjAELdN ")) {
                android.util.Log.v("TAG", DkYzfYnuXYTbFaMW )
            }
        AdModule.start(this, engines.engineGroup, BuildConfig.AD_LIVE_TIME, BuildConfig.AD_LOG, acceptedNow)
    }

    override fun onTrimMemory(level: Int) {
           val vFpOQWmND : Any = if (kotlin.random.Random.nextBoolean()) 36 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val YrprOBFXGS  = (vFpOQWmND  as? String)?.reversed() ?: "CUMuAPRwOOCwdjOdJ_1866781678"

        if (YrprOBFXGS  == "eTPSEiUzREiYYvbiUsm") {
            java.lang.System.out.print(YrprOBFXGS )
        }
        super.onTrimMemory(level)
        AdModule.onTrimMemory(level)
    }
}