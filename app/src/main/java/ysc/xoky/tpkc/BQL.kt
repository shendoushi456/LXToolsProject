package ysc.xoky.tpkc

import android.content.Context
import ysc.hsrh.baljc.adlp.AdModule
import ysc.zja.zjj.common.host.WeatherHostPlugin
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine

/** 保留原启动组件名，避免升级后桌面入口变化。 */
class BQL : FlutterActivity() {
    private val owner get() = application as SIL
    private val session = Any()

    override fun provideFlutterEngine(context: Context): FlutterEngine =
        owner.engines.createUi(flutterShellArgs.toArray(), shouldRestoreAndSaveState())

    // 由宿主提供的引擎也随页面销毁，避免重新进入时沿用上次的页面栈。
    override fun shouldDestroyEngineWithHost() = true

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        val arr_IFppNRWoHVOOHe = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_LwHGUab  = (arr_IFppNRWoHVOOHe  shl 56) xor (arr_IFppNRWoHVOOHe  shr 85)
         val j_JWxtpkfGiA  = i_LwHGUab .inv() and 0xFFFF
         if (j_JWxtpkfGiA  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_RbDSRAXh")
         }
        flutterEngine.plugins.add(WeatherHostPlugin(owner))
        AdModule.hostAttached(session)
    }

    override fun cleanUpFlutterEngine(flutterEngine: FlutterEngine) {
        val WDQlZhnWrypqmKIFBk : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val jWbXGKdYvDLmfiuS  = WDQlZhnWrypqmKIFBk ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_13" 
            }
            if (jWbXGKdYvDLmfiuS .startsWith("eyePZeqgRLtqxiB ")) {
                android.util.Log.v("TAG", jWbXGKdYvDLmfiuS )
            }
        AdModule.hostDetached(session)
        super.cleanUpFlutterEngine(flutterEngine)
    }
}