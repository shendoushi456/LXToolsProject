package com.lx.lxtoolsproject

import com.p.a_b.common.host.WeatherHost
import com.p.a_b.common.host.WeatherHostPlugin
import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine

/** 保留原启动组件名，避免升级后桌面入口变化。 */
class LaunchPageActivity : FlutterActivity() {
    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        // 本模块不依赖自动生成的插件注册器，所有平台调用仅经过本地插件。
        flutterEngine.plugins.add(WeatherHostPlugin(application as WeatherHost))
        flutterEngine.plugins.add(AdSchedulePlugin())
    }

    override fun getInitialRoute(): String = "/"
}
