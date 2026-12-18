package com.lx.lxtoolsproject

import android.app.Application
import android.util.Log
import com.ep.custom_honor_library.adlp.AdPlatform
import io.flutter.FlutterInjector
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.embedding.engine.FlutterEngineGroup
import io.flutter.embedding.engine.dart.DartExecutor.DartEntrypoint

/** 主线程管理。首次打开页面才创建引擎组，调度引擎不持有 Activity 或 FlutterView。 */
internal class AppFlutterEngines(private val app: Application) {
    private var group: FlutterEngineGroup? = null
    private var scheduler: FlutterEngine? = null
    private val sessions = SchedulerSessions(
        { AdPlatform.session.connect(it) }, { AdPlatform.session.disconnect(it) }
    )

    fun createUi(shellArgs: Array<String>, restore: Boolean): FlutterEngine {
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
        if (!sessions.needsNewEngine) return
        scheduler?.let {
            Log.w("AppFlutterEngines", "上次调度引擎未就绪，当前宿主重新创建")
            it.destroy()
        }
        val path = FlutterInjector.instance().flutterLoader().findAppBundlePath()
        val engine = checkNotNull(group).createAndRunEngine(
            FlutterEngineGroup.Options(app)
                .setDartEntrypoint(DartEntrypoint(path, "adSchedulerMain"))
                .setAutomaticallyRegisterPlugins(false)
        )
        val plugin = AdSchedulePlugin(sessions)
        engine.addEngineLifecycleListener(object : FlutterEngine.EngineLifecycleListener {
            override fun onPreEngineRestart() = sessions.reset(plugin)
            override fun onEngineWillDestroy() {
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
        if (!sessions.hasHost) scheduler?.destroy()
    }
}
