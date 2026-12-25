package com.lx.lxtoolsproject

import android.app.Application
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.embedding.engine.FlutterEngineGroup

/** 页面引擎的创建。引擎组按需创建，不持有 Activity 或 FlutterView。 */
internal class AppFlutterEngines(private val app: Application) {
    private var group: FlutterEngineGroup? = null

    /** 页面引擎组。尚未创建时为空，广告调度引擎复用同一个组。 */
    val engineGroup get() = group

    /** 供不经过页面的启动使用：尚未创建时先创建引擎组。 */
    fun requireEngineGroup(): FlutterEngineGroup = group ?: newGroup(emptyArray()).also { group = it }

    fun createUi(shellArgs: Array<String>, restore: Boolean): FlutterEngine {
        val engines = group ?: newGroup(shellArgs).also { group = it }
        return engines.createAndRunEngine(
            FlutterEngineGroup.Options(app)
                .setInitialRoute("/")
                .setWaitForRestorationData(restore)
                .setAutomaticallyRegisterPlugins(false)
        )
    }

    private fun newGroup(shellArgs: Array<String>) = FlutterEngineGroup(app, shellArgs)
}
