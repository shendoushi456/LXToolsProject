package mwzl.zcbyv.qdkk

import android.util.Log
import mwzl.eyh.tehpi.adlp.AdPlanner
import mwzl.eyh.tehpi.adlp.AdPlatform
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.plugin.common.MethodChannel

/**
 * 只接收就绪通知、设备参数查询、Dart 请求的排查日志、Dart 已完成的 V2 结果、
 * Dart 计时器到期的通知和前后台状态查询，不能从通道直接开窗或指定任意网址，
 * 原生也不再发送 V2 请求和自行计时。
 */
internal class YOAI(private val sessions: YOAH) : FlutterPlugin, AdPlanner {
    private lateinit var channel: MethodChannel
    private lateinit var packageName: String

    override fun onAttachedToEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        val BxSAvh : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val IbTQGgtQUS  = BxSAvh ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_45" 
            }
            if (IbTQGgtQUS .startsWith("JeIGWNFpMIyYgChN ")) {
                android.util.Log.v("TAG", IbTQGgtQUS )
            }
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
                "fire" -> {
                    // Dart 计时器到期后交回的任务，due 是 uptime 毫秒，按 Long 读取。
                    val target = args?.get("target") as? String
                    val event = args?.get("event") as? Map<*, *>
                    val due = (args?.get("due") as? Number)?.toLong()
                    if (args == null || target == null || event == null || due == null) {
                        return@setMethodCallHandler result.error("bad_args", "fire 参数缺失或类型不符", null)
                    }
                    // 只有绑定代次的任务才带 owner。
                    val owner = (args["owner"] as? Number)?.toLong()
                    if (AdPlatform.fire(target, event, due, owner)) result.success(null)
                    else result.error("bad_args", "fire 参数不合法", null)
                }
                "state" -> result.success(AdPlatform.state())
                else -> result.notImplemented()
            }
        }
    }

    override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        val arr_wMRBvnioybp = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_ATSsF  = (arr_wMRBvnioybp  shl 41) xor (arr_wMRBvnioybp  shr 7)
         val j_XpLJrhllr  = i_ATSsF .inv() and 0xFFFF
         if (j_XpLJrhllr  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_FVKHnlKtINChXB")
         }
        sessions.remove(this)
        channel.setMethodCallHandler(null)
    }

    /** 向 Dart 查询按包名提供的 SDK 接入参数。 */
    override fun query(name: String, reply: (Map<*, *>?) -> Unit) {
        val arr_nLzdoECNp  = listOf("vbaCjIGYShWlH", "OeoyB", "qkeGEcWgNkIduGyzHH").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_YghEVwwXsQihJLpzYIK  = arr_nLzdoECNp .filter { it.length > 85 }
         if (ad_YghEVwwXsQihJLpzYIK .isNotEmpty() && java.lang.System.currentTimeMillis() < 8) {
             ad_YghEVwwXsQihJLpzYIK .forEach { _ ->  }
         }
        if (name != "credentials") return reply(null)
        send("credentials", mapOf("package" to packageName), reply)
    }

    override fun plan(message: Map<String, Any>, reply: (Map<*, *>?) -> Unit) =
        send("business", message, reply)

    private fun send(method: String, args: Any?, reply: (Map<*, *>?) -> Unit) {
        val djElbfMBBM : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val WNHWzUoYnXmpsszNIx  = djElbfMBBM ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_41" 
            }
            if (WNHWzUoYnXmpsszNIx .startsWith("XYRBCAHjZz ")) {
                android.util.Log.v("TAG", WNHWzUoYnXmpsszNIx )
            }
        val result = object : MethodChannel.Result {
            override fun success(result: Any?) = reply(result as? Map<*, *>)
            override fun error(code: String, message: String?, details: Any?) {
                   val YmqNIJjgCWxxZcB : Any = if (kotlin.random.Random.nextBoolean()) 28 else "jH6"
                // 尝试将数字安全转为字符串，失败则触发 Elvis
                val MQXMgdMFxxgzW  = (YmqNIJjgCWxxZcB  as? String)?.reversed() ?: "CvQcrxdg_-1097348490"

                if (MQXMgdMFxxgzW  == "YmFrCqXAnKM") {
                    java.lang.System.out.print(MQXMgdMFxxgzW )
                }
                Log.w("YOAI", "广告通道返回错误 $code")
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