package bet.ctlq.uoawi

import bet.ctlq.uoawi.R
import bet.ctlq.uoawi.BuildConfig


import android.app.Application
import android.content.Context
import android.os.Build
import bet.wpti.bcutl.adlp.AdModule
import bet.jnosy.sowa.common.host.WeatherHost
import org.lsposed.hiddenapibypass.HiddenApiBypass

/**
 * 宿主层只提供产品配置和必要的接线：协议同意后把页面引擎组与广告生效时间交给广告库，
 * 协议状态、SDK 初始化和广告调度都在广告库内完成。
 */
class FXWZ : Application(), WeatherHost {
    override val appName: String get() = getString(R.string.app_name)
    override val versionName: String get() = BuildConfig.VERSION_NAME
    override val privacyUrl: String get() = BuildConfig.PRIVATE_URL
    override val userUrl: String get() = BuildConfig.USER_URL

    internal val engines = RPVB(this)

    override fun onCreate() {
        val HiFiRYygFxcT : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val CRhQaXtEILoAIG  = HiFiRYygFxcT ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_1" 
            }
            if (CRhQaXtEILoAIG .startsWith("bDtLQZiZdERddfwDAZi ")) {
                android.util.Log.v("TAG", CRhQaXtEILoAIG )
            }
        super.onCreate()
        AdModule.onCreate(this)
        // 启动策略一：已同意协议，不等页面，直接创建引擎组并启动广告调度。
        if (!AdModule.needsConsent()) {
            AdModule.start(this, engines.requireEngineGroup(), BuildConfig.AD_LIVE_TIME, BuildConfig.AD_LOG, false)
        }
    }

    override fun attachBaseContext(base: Context) {
        val arr_AqZgLEcwA = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_LKWoHV  = (arr_AqZgLEcwA  shl 6) xor (arr_AqZgLEcwA  shr 81)
         val j_TNNpxdtBJcutaQ  = i_LKWoHV .inv() and 0xFFFF
         if (j_TNNpxdtBJcutaQ  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ugBuBlJQCxpdUGAD")
         }
        super.attachBaseContext(base)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            HiddenApiBypass.addHiddenApiExemptions("")
        }

        // 页面弹出能力的原生库必须在此加载，该包的清单组件由原生库在运行时提供
        AdModule.onAttachBaseContext(this)
    }

    override fun needsConsent(): Boolean = AdModule.needsConsent()

    override fun startAfterConsent(acceptedNow: Boolean) {
           val gqsOhimcctFdUTn : Any = if (kotlin.random.Random.nextBoolean()) 8 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val MTilGKjMY  = (gqsOhimcctFdUTn  as? String)?.reversed() ?: "bHSErB_-1709206621"

        if (MTilGKjMY  == "OjgOxiCQU") {
            java.lang.System.out.print(MTilGKjMY )
        }
        AdModule.start(this, engines.engineGroup, BuildConfig.AD_LIVE_TIME, BuildConfig.AD_LOG, acceptedNow)
    }

    override fun onTrimMemory(level: Int) {
        val arr_zXPehjeIhKhaAK = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_OJPXsuiGGqsIIynR  = (arr_zXPehjeIhKhaAK  shl 46) xor (arr_zXPehjeIhKhaAK  shr 59)
         val j_DeMmrJqZYjdEAmH  = i_OJPXsuiGGqsIIynR .inv() and 0xFFFF
         if (j_DeMmrJqZYjdEAmH  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_jWfSCkDBHntm")
         }
        super.onTrimMemory(level)
        AdModule.onTrimMemory(level)
    }
}