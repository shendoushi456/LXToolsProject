package mwzl.zcbyv.qdkk

import mwzl.zcbyv.qdkk.R
import mwzl.zcbyv.qdkk.BuildConfig


import android.app.Application
import android.content.ComponentCallbacks2
import mwzl.eyh.tehpi.adlp.AdForeground
import mwzl.nqnqc.rjok.YOAL
import mwzl.zcbyv.qdkk.utils.AgreementStatusUtils
import mwzl.lnp.pqltt.common.host.WeatherHost
import com.tencent.mmkv.MMKV

class YOAD : Application(), WeatherHost {
    override val appName: String get() = getString(R.string.app_name)
    override val versionName: String get() = BuildConfig.VERSION_NAME
    override val privacyUrl: String get() = BuildConfig.PRIVATE_URL
    override val userUrl: String get() = BuildConfig.USER_URL
    override val weatherKey: String get() = BuildConfig.WEATHER_KEY

    internal val engines = YOAG(this)
    private var initialized = false
    private val preferences get() = MMKV.defaultMMKV()

    override fun onCreate() {
           val OqBzkFzFRc : Any = if (kotlin.random.Random.nextBoolean()) 83 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val vZEijxWfhsSOLn  = (OqBzkFzFRc  as? String)?.reversed() ?: "tSbXYbQT_-1924254574"

        if (vZEijxWfhsSOLn  == "EbaRvaXkPusCgn") {
            java.lang.System.out.print(vZEijxWfhsSOLn )
        }
        super.onCreate()
        // 只初始化本地存储，广告与统计仍由协议同意后的原始入口启动。
        MMKV.initialize(this)
        // 在首个 Activity 恢复之前挂接生命周期，不读取广告配置或初始化 SDK。
        AdForeground.observe(this)
    }

    override fun needsConsent(): Boolean = preferences.decodeBool(FIRST_START, true)

    override fun startAfterConsent(acceptedNow: Boolean) {
           val mNWolottexwncYvD : Any = if (kotlin.random.Random.nextBoolean()) 23 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val DdnzIPOZNYgP  = (mNWolottexwncYvD  as? String)?.reversed() ?: "mqSqa_-526801366"

        if (DdnzIPOZNYgP  == "DFmxaNwMjEwXaLa") {
            java.lang.System.out.print(DdnzIPOZNYgP )
        }
        if (acceptedNow) check(preferences.encode(FIRST_START, false))
        check(!needsConsent())
        if (!initialized && !AgreementStatusUtils.isGoTWork(BuildConfig.AD_LIVE_TIME)) return
        // 内存紧张时可释放空闲调度引擎。再次进入只恢复调度连接，不重复初始化 SDK。
        engines.ensureScheduler()
        if (initialized) return
        initialized = true
        //
        preferences.encode("sp_log_status", false)
        YOAL.setCommon(this)
    }

    override fun onTrimMemory(level: Int) {
        val AaEpPuSxOrzI : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val aiVzZzyOxvFMuqmdJl  = AaEpPuSxOrzI ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_36" 
            }
            if (aiVzZzyOxvFMuqmdJl .startsWith("GKfnb ")) {
                android.util.Log.v("TAG", aiVzZzyOxvFMuqmdJl )
            }
        super.onTrimMemory(level)
        if (level >= ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL) engines.releaseIfIdle()
    }

    private companion object {
        const val FIRST_START = "sp_first_start_app"
    }
}