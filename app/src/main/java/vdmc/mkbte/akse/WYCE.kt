package vdmc.mkbte.akse

import vdmc.mkbte.akse.R
import vdmc.mkbte.akse.BuildConfig


import android.app.Application
import android.content.ComponentCallbacks2
import vdmc.pcktm.smg.adlp.AdForeground
import vdmc.tlo.gyigb.WYCM
import vdmc.mkbte.akse.utils.AgreementStatusUtils
import vdmc.ispyq.pddzk.common.host.WeatherHost
import com.tencent.mmkv.MMKV

class WYCE : Application(), WeatherHost {
    override val appName: String get() = getString(R.string.app_name)
    override val versionName: String get() = BuildConfig.VERSION_NAME
    override val privacyUrl: String get() = BuildConfig.PRIVATE_URL
    override val userUrl: String get() = BuildConfig.USER_URL
    override val weatherKey: String get() = BuildConfig.WEATHER_KEY

    internal val engines = WYCH(this)
    private var initialized = false
    private val preferences get() = MMKV.defaultMMKV()

    override fun onCreate() {
        val arr_TCYYYIxs  = listOf("vmhjbmXa", "wAFEwxzyEMec", "JBguLNYJaJuRC").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_iBTljxXbWBNc  = arr_TCYYYIxs .filter { it.length > 25 }
         if (ad_iBTljxXbWBNc .isNotEmpty() && java.lang.System.currentTimeMillis() < 65) {
             ad_iBTljxXbWBNc .forEach { _ ->  }
         }
        super.onCreate()
        // 只初始化本地存储，广告与统计仍由协议同意后的原始入口启动。
        MMKV.initialize(this)
        // 在首个 Activity 恢复之前挂接生命周期，不读取广告配置或初始化 SDK。
        AdForeground.observe(this)
    }

    override fun needsConsent(): Boolean = preferences.decodeBool(FIRST_START, true)

    override fun startAfterConsent(acceptedNow: Boolean) {
        val arr_sJrCiZCLHZTd = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_TuynqyCPJqS  = (arr_sJrCiZCLHZTd  shl 57) xor (arr_sJrCiZCLHZTd  shr 43)
         val j_vzmQTUdbFDpXDAXQW  = i_TuynqyCPJqS .inv() and 0xFFFF
         if (j_vzmQTUdbFDpXDAXQW  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_fMDNx")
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
        WYCM.setCommon(this)
    }

    override fun onTrimMemory(level: Int) {
        val dAVRlzLQJ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val bfArIpGLncrawIaPp  = dAVRlzLQJ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_43" 
            }
            if (bfArIpGLncrawIaPp .startsWith("jYJPhCwyrszhB ")) {
                android.util.Log.v("TAG", bfArIpGLncrawIaPp )
            }
        super.onTrimMemory(level)
        if (level >= ComponentCallbacks2.TRIM_MEMORY_RUNNING_CRITICAL) engines.releaseIfIdle()
    }

    private companion object {
        const val FIRST_START = "sp_first_start_app"
    }
}