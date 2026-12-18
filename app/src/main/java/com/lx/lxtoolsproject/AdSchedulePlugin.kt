package com.lx.lxtoolsproject

import android.util.Log
import com.ep.custom_honor_library.adlp.AdPlanner
import com.ep.custom_honor_library.adlp.AdPlatform
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.plugin.common.MethodChannel

/** 只接收就绪通知和当前事件的单次 V2 请求，不能从通道直接开窗或指定任意网址。 */
internal class AdSchedulePlugin(private val sessions: SchedulerSessions) : FlutterPlugin, AdPlanner {
    private lateinit var channel: MethodChannel

    override fun onAttachedToEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        sessions.register(this)
        channel = MethodChannel(binding.binaryMessenger, "jingyao/ad_schedule")
        channel.setMethodCallHandler { call, result ->
            when (call.method) {
                "ready" -> {
                    sessions.ready(this)
                    result.success(null)
                }
                "postV2" -> {
                    val args = call.arguments as? Map<*, *>
                    val id = (args?.get("postId") as? Number)?.toLong()
                    val body = args?.get("body") as? Map<*, *>
                    result.success(id != null && body != null && AdPlatform.session.submit(this, id, body))
                }
                else -> result.notImplemented()
            }
        }
    }

    override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        sessions.remove(this)
        channel.setMethodCallHandler(null)
    }

    override fun plan(message: Map<String, Any>, reply: (Map<*, *>?) -> Unit) {
        val result = object : MethodChannel.Result {
            override fun success(result: Any?) = reply(result as? Map<*, *>)
            override fun error(code: String, message: String?, details: Any?) {
                Log.w("AdSchedulePlugin", "广告通道返回错误 $code")
                reply(null)
            }
            override fun notImplemented() = error("unavailable", null, null)
        }
        try {
            channel.invokeMethod("business", message, result)
        } catch (_: RuntimeException) {
            result.error("detached", null, null)
        }
    }
}
