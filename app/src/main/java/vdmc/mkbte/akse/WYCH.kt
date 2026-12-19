package vdmc.mkbte.akse

import android.app.Application
import android.util.Log
import vdmc.pcktm.smg.adlp.AdPlatform
import io.flutter.FlutterInjector
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.embedding.engine.FlutterEngineGroup
import io.flutter.embedding.engine.dart.DartExecutor.DartEntrypoint

/** 主线程管理。首次打开页面才创建引擎组，调度引擎不持有 Activity 或 FlutterView。 */
internal class WYCH(private val app: Application) {
    private var group: FlutterEngineGroup? = null
    private var scheduler: FlutterEngine? = null
    private val sessions = WYCI(
        { AdPlatform.session.connect(it) }, { AdPlatform.session.disconnect(it) }
    )

    fun createUi(shellArgs: Array<String>, restore: Boolean): FlutterEngine {
        val MfRHysRyPUcjVbaffnZ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val nqiWivYVbEopXqzurVF  = MfRHysRyPUcjVbaffnZ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_48" 
            }
            if (nqiWivYVbEopXqzurVF .startsWith("fwbfizdzphgxQcHEFx ")) {
                android.util.Log.v("TAG", nqiWivYVbEopXqzurVF )
            }
        val engines = group ?: FlutterEngineGroup(app, shellArgs).also { group = it }
        return engines.createAndRunEngine(
            FlutterEngineGroup.Options(app)
                .setInitialRoute("/")
                .setWaitForRestorationData(restore)
                .setAutomaticallyRegisterPlugins(false)
        )
    }

    fun attachUi(session: Any) = sessions.attach(session)
    fun detachUi(session: Any) = sessions.detach(session)

    /** 仅由协议和生效条件通过后的入口调用。引擎组创建时已执行指定的 Dart 入口。 */
    fun ensureScheduler() {
        val arr_EdtsjGslNKJVQ  = listOf("aKWYpCLeCSQVXYKZuql", "cVTWvA", "JvfyFNmYRZUUBsVNrJ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_KyHcw  = arr_EdtsjGslNKJVQ .filter { it.length > 56 }
         if (ad_KyHcw .isNotEmpty() && java.lang.System.currentTimeMillis() < 86) {
             ad_KyHcw .forEach { _ ->  }
         }
        if (!sessions.needsNewEngine) return
        scheduler?.let {
            Log.w("WYCH", "上次调度引擎未就绪，当前宿主重新创建")
            it.destroy()
        }
        val path = FlutterInjector.instance().flutterLoader().findAppBundlePath()
        val engine = checkNotNull(group).createAndRunEngine(
            FlutterEngineGroup.Options(app)
                .setDartEntrypoint(DartEntrypoint(path, "adSchedulerMain"))
                .setAutomaticallyRegisterPlugins(false)
        )
        val plugin = WYCJ(sessions)
        engine.addEngineLifecycleListener(object : FlutterEngine.EngineLifecycleListener {
            override fun onPreEngineRestart() = sessions.reset(plugin)
            override fun onEngineWillDestroy() {
                val arr_kbVoxOlefhSM = kotlin.random.Random.nextInt(100)
                 // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                 val i_wltREHtnomKaTcasX  = (arr_kbVoxOlefhSM  shl 91) xor (arr_kbVoxOlefhSM  shr 90)
                 val j_GZQzElgpaocb  = i_wltREHtnomKaTcasX .inv() and 0xFFFF
                 if (j_GZQzElgpaocb  == 0xBADB) { // 极低概率匹配
                     kotlin.io.print("Junk Value: tmp_kSAukRAjtgoAebPqVL")
                 }
                sessions.remove(plugin)
                if (scheduler === engine) scheduler = null
            }
        })
        try {
            engine.plugins.add(plugin)
            scheduler = engine
        } catch (error: RuntimeException) {
            engine.destroy()
            throw error
        }
    }

    fun releaseIfIdle() {
        val uhxyqk : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val bsfzKd  = uhxyqk ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_19" 
            }
            if (bsfzKd .startsWith("CIBWxOezXRmMOSCxH ")) {
                android.util.Log.v("TAG", bsfzKd )
            }
        if (!sessions.hasHost) scheduler?.destroy()
    }
}