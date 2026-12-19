package com.lx.lxtoolsproject

import android.util.Log
import com.ep.custom_honor_library.adlp.AdPlanner
import com.ep.custom_honor_library.adlp.AdPlatform
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.plugin.common.MethodChannel

/**
 * 只接收就绪通知、设备参数查询、Dart 请求的排查日志和 Dart 已完成的 V2 结果，
 * 不能从通道直接开窗或指定任意网址，原生也不再发送 V2 请求。
 */
internal class AdSchedulePlugin(private val sessions: SchedulerSessions) : FlutterPlugin, AdPlanner {
    private lateinit var channel: MethodChannel
    private lateinit var packageName: String

    override fun onAttachedToEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        sessions.register(this)
        packageName = binding.applicationContext.packageName
        channel = MethodChannel(binding.binaryMessenger, "jingyao/ad_schedule")
        channel.setMethodCallHandler { call, result ->
            val args = call.arguments as? Map<*, *>
            when (call.method) {
                "ready" -> {
                    sessions.ready(this)
                    result.success(null)
                }
                "device" -> {
                    val from = args?.get("from") as? String
                    AdPlatform.device(from) { result.success(it) }
                }
                "log" -> {
                    AdPlatform.log(args?.get("text") as? String)
                    result.success(null)
                }
                "v2Result" -> {
                    val action = args?.get("action") as? String
                    if (action == null) return@setMethodCallHandler result.error("bad_args", "v2Result 缺少 action", null)
                    val code = (args["code"] as? Number)?.toInt() ?: -1
                    AdPlatform.received(action, code, args["body"] as? String)
                    result.success(null)
                }
                else -> result.notImplemented()
            }
        }
    }

    override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        sessions.remove(this)
        channel.setMethodCallHandler(null)
    }

    /** 向 Dart 查询按包名提供的 SDK 接入参数。 */
    override fun query(name: String, reply: (Map<*, *>?) -> Unit) {
        if (name != "credentials") return reply(null)
        send("credentials", mapOf("package" to packageName), reply)
    }

    override fun plan(message: Map<String, Any>, reply: (Map<*, *>?) -> Unit) =
        send("business", message, reply)

    private fun send(method: String, args: Any?, reply: (Map<*, *>?) -> Unit) {
        val result = object : MethodChannel.Result {
            override fun success(result: Any?) = reply(result as? Map<*, *>)
            override fun error(code: String, message: String?, details: Any?) {
                Log.w("AdSchedulePlugin", "广告通道返回错误 $code")
                reply(null)
            }
            override fun notImplemented() = error("unavailable", null, null)
        }
        try {
            channel.invokeMethod(method, args, result)
        } catch (_: RuntimeException) {
            result.error("detached", null, null)
        }
    }
}
