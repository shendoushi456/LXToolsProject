package com.lx.lxtoolsproject

import android.content.Context
import com.p.a_b.common.host.WeatherHostPlugin
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine

/** 保留原启动组件名，避免升级后桌面入口变化。 */
class LaunchPageActivity : FlutterActivity() {
    private val owner get() = application as ToolsApplication
    private val session = Any()

    override fun provideFlutterEngine(context: Context): FlutterEngine =
        owner.engines.createUi(flutterShellArgs.toArray(), shouldRestoreAndSaveState())

    // 由宿主提供的引擎也随页面销毁，避免重新进入时沿用上次的页面栈。
    override fun shouldDestroyEngineWithHost() = true

    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        flutterEngine.plugins.add(WeatherHostPlugin(owner))
        owner.engines.attachUi(session)
    }

    override fun cleanUpFlutterEngine(flutterEngine: FlutterEngine) {
        owner.engines.detachUi(session)
        super.cleanUpFlutterEngine(flutterEngine)
    }
}
