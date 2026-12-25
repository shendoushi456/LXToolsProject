package com.lx.lxtoolsproject

import android.app.Application
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.embedding.engine.FlutterEngineGroup

/** 页面引擎的创建。首次打开页面才创建引擎组，不持有 Activity 或 FlutterView。 */
internal class AppFlutterEngines(private val app: Application) {
    private var group: FlutterEngineGroup? = null

    /** 页面引擎组。广告调度引擎复用同一个组，由宿主在启动广告时交给广告库。 */
    val engineGroup get() = group

    fun createUi(shellArgs: Array<String>, restore: Boolean): FlutterEngine {
        val engines = group ?: FlutterEngineGroup(app, shellArgs).also { group = it }
        return engines.createAndRunEngine(
            FlutterEngineGroup.Options(app)
                .setInitialRoute("/")
                .setWaitForRestorationData(restore)
                .setAutomaticallyRegisterPlugins(false)
        )
    }
}
