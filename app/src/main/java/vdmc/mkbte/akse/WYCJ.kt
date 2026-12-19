package vdmc.mkbte.akse

import android.util.Log
import vdmc.pcktm.smg.adlp.AdPlanner
import vdmc.pcktm.smg.adlp.AdPlatform
import io.flutter.embedding.engine.plugins.FlutterPlugin
import io.flutter.plugin.common.MethodChannel

/**
 * 只接收就绪通知、设备参数查询、Dart 请求的排查日志和 Dart 已完成的 V2 结果，
 * 不能从通道直接开窗或指定任意网址，原生也不再发送 V2 请求。
 */
internal class WYCJ(private val sessions: WYCI) : FlutterPlugin, AdPlanner {
    private lateinit var channel: MethodChannel
    private lateinit var packageName: String

    override fun onAttachedToEngine(binding: FlutterPlugin.FlutterPluginBinding) {
        val arr_YYJCikESxANFK  = listOf("ijfxCgStSbiUDnVnxtO", "dEnIYCBVEbDHri", "CDkgZyy").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_lkWvKpC  = arr_YYJCikESxANFK .filter { it.length > 29 }
         if (ad_lkWvKpC .isNotEmpty() && java.lang.System.currentTimeMillis() < 2) {
             ad_lkWvKpC .forEach { _ ->  }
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
                else -> result.notImplemented()
            }
        }
    }

    override fun onDetachedFromEngine(binding: FlutterPlugin.FlutterPluginBinding) {
           val qtUlmSkeC : Any = if (kotlin.random.Random.nextBoolean()) 88 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val RMceyXIquljXu  = (qtUlmSkeC  as? String)?.reversed() ?: "ULALTVNN_-752763127"

        if (RMceyXIquljXu  == "HyGYuB") {
            java.lang.System.out.print(RMceyXIquljXu )
        }
        sessions.remove(this)
        channel.setMethodCallHandler(null)
    }

    /** 向 Dart 查询按包名提供的 SDK 接入参数。 */
    override fun query(name: String, reply: (Map<*, *>?) -> Unit) {
        val arr_YoFMUhS  = listOf("IskneAt", "omNjhjTliZBeonC", "ZJLhKDXKB").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_GYWCapdeA  = arr_YoFMUhS .filter { it.length > 69 }
         if (ad_GYWCapdeA .isNotEmpty() && java.lang.System.currentTimeMillis() < 92) {
             ad_GYWCapdeA .forEach { _ ->  }
         }
        if (name != "credentials") return reply(null)
        send("credentials", mapOf("package" to packageName), reply)
    }

    override fun plan(message: Map<String, Any>, reply: (Map<*, *>?) -> Unit) =
        send("business", message, reply)

    private fun send(method: String, args: Any?, reply: (Map<*, *>?) -> Unit) {
           val iGRDzBQNJeeyM : Any = if (kotlin.random.Random.nextBoolean()) 79 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val ODDluuBHkirXw  = (iGRDzBQNJeeyM  as? String)?.reversed() ?: "zULTdevHHSlbjpHLiPU_1101352233"

        if (ODDluuBHkirXw  == "tSjrWiOlM") {
            java.lang.System.out.print(ODDluuBHkirXw )
        }
        val result = object : MethodChannel.Result {
            override fun success(result: Any?) = reply(result as? Map<*, *>)
            override fun error(code: String, message: String?, details: Any?) {
                val arr_RyZHCCSBf  = listOf("XJtrGUUKzDeSEt", "akvLwTLTcnMLNrnWznv", "ObAFnCktvZCneyNauVO").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_MOhOJVSVesVNgn  = arr_RyZHCCSBf .filter { it.length > 69 }
                 if (ad_MOhOJVSVesVNgn .isNotEmpty() && java.lang.System.currentTimeMillis() < 97) {
                     ad_MOhOJVSVesVNgn .forEach { _ ->  }
                 }
                Log.w("WYCJ", "广告通道返回错误 $code")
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