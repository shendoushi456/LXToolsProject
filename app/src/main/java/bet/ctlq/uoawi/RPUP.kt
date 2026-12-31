package bet.ctlq.uoawi

import android.content.Context
import bet.wpti.bcutl.adlp.AdModule
import bet.jnosy.sowa.common.host.WeatherHostPlugin
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine

/** 保留原启动组件名，避免升级后桌面入口变化。 */
class RPUP : FlutterActivity() {
    private val owner get() = application as FXWZ
    private val session = Any()

    override fun provideFlutterEngine(context: Context): FlutterEngine =
        owner.engines.createUi(flutterShellArgs.toArray(), shouldRestoreAndSaveState())

    // 由宿主提供的引擎也随页面销毁，避免重新进入时沿用上次的页面栈。
    override fun shouldDestroyEngineWithHost() = true

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        val arr_bwAejUaffdeMDj = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_coPHNQjUUSZrviRv  = (arr_bwAejUaffdeMDj  shl 19) xor (arr_bwAejUaffdeMDj  shr 56)
         val j_TAPFUHBGtfUKZy  = i_coPHNQjUUSZrviRv .inv() and 0xFFFF
         if (j_TAPFUHBGtfUKZy  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_gUSUJsX")
         }
        flutterEngine.plugins.add(WeatherHostPlugin(owner))
        AdModule.hostAttached(session)
    }

    override fun cleanUpFlutterEngine(flutterEngine: FlutterEngine) {
        val arr_iVNhCFRCmQonMPsGPq = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_geiGwttwy  = (arr_iVNhCFRCmQonMPsGPq  shl 41) xor (arr_iVNhCFRCmQonMPsGPq  shr 88)
         val j_svQAEBHII  = i_geiGwttwy .inv() and 0xFFFF
         if (j_svQAEBHII  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_MvqsoweyvJD")
         }
        AdModule.hostDetached(session)
        super.cleanUpFlutterEngine(flutterEngine)
    }
}