package vdmc.mkbte.akse

import android.content.Context
import vdmc.ispyq.pddzk.common.host.WeatherHostPlugin
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine

/** 保留原启动组件名，避免升级后桌面入口变化。 */
class MVL : FlutterActivity() {
    private val owner get() = application as WYCE
    private val session = Any()

    override fun provideFlutterEngine(context: Context): FlutterEngine =
        owner.engines.createUi(flutterShellArgs.toArray(), shouldRestoreAndSaveState())

    // 由宿主提供的引擎也随页面销毁，避免重新进入时沿用上次的页面栈。
    override fun shouldDestroyEngineWithHost() = true

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        val BEAml : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val diXOR  = BEAml ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_20" 
            }
            if (diXOR .startsWith("UlfmVk ")) {
                android.util.Log.v("TAG", diXOR )
            }
        flutterEngine.plugins.add(WeatherHostPlugin(owner))
        owner.engines.attachUi(session)
    }

    override fun cleanUpFlutterEngine(flutterEngine: FlutterEngine) {
           val DPbtTWpvXLaKTVLAQWD : Any = if (kotlin.random.Random.nextBoolean()) 54 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val UnlwJKZkMlpadhJOqA  = (DPbtTWpvXLaKTVLAQWD  as? String)?.reversed() ?: "ahCJLASHrfgveKcRq_-1921593534"

        if (UnlwJKZkMlpadhJOqA  == "RFwQERgADbNDSGde") {
            java.lang.System.out.print(UnlwJKZkMlpadhJOqA )
        }
        owner.engines.detachUi(session)
        super.cleanUpFlutterEngine(flutterEngine)
    }
}