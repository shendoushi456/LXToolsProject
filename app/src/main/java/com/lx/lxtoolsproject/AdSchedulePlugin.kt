package com.lx.lxtoolsproject

import android.util.Log
import com.ep.custom_honor_library.adlp.AdPlanner
import com.ep.custom_honor_library.adlp.AdRuntime
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.plugin.common.MethodChannel

/** 只接收就绪通知和当前事件的单次 V2 请求，不能从通道直接开窗或指定任意网址。 */
class AdSchedulePlugin : FlutterPlugin, AdPlanner {
    private lateinit var channel: MethodChannel

    override fun onAttachedToEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        channel = MethodChannel(binding.binaryMessenger, "jingyao/ad_schedule")
        channel.setMethodCallHandler { call, result ->
            when (call.method) {
                "ready" -> {
                    AdRuntime.connect(this)
                    result.success(null)
                }
                "postV2" -> {
                    val args = call.arguments as? Map<*, *>
                    val id = (args?.get("postId") as? Number)?.toLong()
                    val body = args?.get("body") as? Map<*, *>
                    result.success(id != null && body != null && AdRuntime.submit(this, id, body))
                }
                else -> result.notImplemented()
            }
        }
    }

    override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        AdRuntime.disconnect(this)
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
            val method = if ("operation" in message) "business" else "plan"
            channel.invokeMethod(method, message, result)
        } catch (_: RuntimeException) {
            result.error("detached", null, null)
        }
    }
}
