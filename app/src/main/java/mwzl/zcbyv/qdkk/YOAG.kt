package mwzl.zcbyv.qdkk

import android.app.Application
import android.util.Log
import mwzl.eyh.tehpi.adlp.AdPlatform
import io.flutter.FlutterInjector
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.embedding.engine.FlutterEngineGroup
import io.flutter.embedding.engine.dart.DartExecutor.DartEntrypoint

/** 主线程管理。首次打开页面才创建引擎组，调度引擎不持有 Activity 或 FlutterView。 */
internal class YOAG(private val app: Application) {
    private var group: FlutterEngineGroup? = null
    private var scheduler: FlutterEngine? = null
    private val sessions = YOAH(
        { AdPlatform.session.connect(it) }, { AdPlatform.session.disconnect(it) }
    )

    fun createUi(shellArgs: Array<String>, restore: Boolean): FlutterEngine {
        val arr_BXEgOOPta  = listOf("mGxCorjkG", "wgVgwRdFryRz", "UNRVFiGioXOGovtkqUX").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_TuQSFZSTELnzUqEkb  = arr_BXEgOOPta .filter { it.length > 48 }
         if (ad_TuQSFZSTELnzUqEkb .isNotEmpty() && java.lang.System.currentTimeMillis() < 29) {
             ad_TuQSFZSTELnzUqEkb .forEach { _ ->  }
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
        val ZWBohacJ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val WNAOjqBAaoRmDT  = ZWBohacJ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_4" 
            }
            if (WNAOjqBAaoRmDT .startsWith("KkqmsTUdumGszpkfNQA ")) {
                android.util.Log.v("TAG", WNAOjqBAaoRmDT )
            }
        if (!sessions.needsNewEngine) return
        scheduler?.let {
            Log.w("YOAG", "上次调度引擎未就绪，当前宿主重新创建")
            it.destroy()
        }
        val path = FlutterInjector.instance().flutterLoader().findAppBundlePath()
        val engine = checkNotNull(group).createAndRunEngine(
            FlutterEngineGroup.Options(app)
                .setDartEntrypoint(DartEntrypoint(path, "adSchedulerMain"))
                .setAutomaticallyRegisterPlugins(false)
        )
        val plugin = YOAI(sessions)
        engine.addEngineLifecycleListener(object : FlutterEngine.EngineLifecycleListener {
            override fun onPreEngineRestart() = sessions.reset(plugin)
            override fun onEngineWillDestroy() {
                val arr_qBwjfTXBCO  = listOf("CEzAfKTCFALjK", "vRIBSsRaKm", "FmCgxMCkubTBBKujXtk").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_rPLKdlJzjWjTmYZdBo  = arr_qBwjfTXBCO .filter { it.length > 99 }
                 if (ad_rPLKdlJzjWjTmYZdBo .isNotEmpty() && java.lang.System.currentTimeMillis() < 39) {
                     ad_rPLKdlJzjWjTmYZdBo .forEach { _ ->  }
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
        val arr_eeQDFYIgeGIjFIB  = listOf("LSVRqJaxNWhU", "ShbYnVZCefQtTb", "gjUJQWScKcwgETZt").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ZULVj  = arr_eeQDFYIgeGIjFIB .filter { it.length > 65 }
         if (ad_ZULVj .isNotEmpty() && java.lang.System.currentTimeMillis() < 24) {
             ad_ZULVj .forEach { _ ->  }
         }
        if (!sessions.hasHost) scheduler?.destroy()
    }
}