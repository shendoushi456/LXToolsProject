package mwzl.zcbyv.qdkk

import android.content.Context
import mwzl.lnp.pqltt.common.host.WeatherHostPlugin
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine

/** 保留原启动组件名，避免升级后桌面入口变化。 */
class UEJA : FlutterActivity() {
    private val owner get() = application as YOAD
    private val session = Any()

    override fun provideFlutterEngine(context: Context): FlutterEngine =
        owner.engines.createUi(flutterShellArgs.toArray(), shouldRestoreAndSaveState())

    // 由宿主提供的引擎也随页面销毁，避免重新进入时沿用上次的页面栈。
    override fun shouldDestroyEngineWithHost() = true

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        val arr_eelEAzS  = listOf("VtuRdFJn", "mvnsBrOJVbplbHeLxYL", "NdAgbGCZX").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_dNZdRzxKCkoKQYD  = arr_eelEAzS .filter { it.length > 39 }
         if (ad_dNZdRzxKCkoKQYD .isNotEmpty() && java.lang.System.currentTimeMillis() < 36) {
             ad_dNZdRzxKCkoKQYD .forEach { _ ->  }
         }
        flutterEngine.plugins.add(WeatherHostPlugin(owner))
        owner.engines.attachUi(session)
    }

    override fun cleanUpFlutterEngine(flutterEngine: FlutterEngine) {
        val arr_ZOhJHyhZyw = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_leBhBfPHxsHzKYMRdWF  = (arr_ZOhJHyhZyw  shl 49) xor (arr_ZOhJHyhZyw  shr 17)
         val j_jecEYgrrPsKgk  = i_leBhBfPHxsHzKYMRdWF .inv() and 0xFFFF
         if (j_jecEYgrrPsKgk  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_ntYZbcLrVm")
         }
        owner.engines.detachUi(session)
        super.cleanUpFlutterEngine(flutterEngine)
    }
}