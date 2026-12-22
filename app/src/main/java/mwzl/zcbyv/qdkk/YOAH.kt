package mwzl.zcbyv.qdkk

import mwzl.eyh.tehpi.adlp.AdPlanner

/**
 * 调度引擎可以比页面活得更久，但每次展示仍只属于当时的宿主会话。
 * 只记录页面的独立标记，不保存 Activity。SDK 页面遮挡宿主不等于宿主已销毁。
 */
internal class YOAH(
    private val connect: (AdPlanner) -> Unit,
    private val disconnect: (AdPlanner) -> Unit
) {
    private val hosts = linkedSetOf<Any>()
    val hasHost get() = hosts.isNotEmpty()
    private var port: AdPlanner? = null
    private var ready = false
    private var pendingHost: Any? = null
    private var connectedHost: Any? = null

    // 上次入口从未就绪时，仅在新宿主重新通过授权检查后重建一次，避免循环重试。
    val needsNewEngine get() = hasHost && (port == null || (!ready && pendingHost !== hosts.last()))

    fun attach(host: Any) {
        val arr_ElyhMKSdEIQI  = listOf("vxaUC", "ewjGPLok", "RxTCxKg").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_QsyDEWxuTdCuS  = arr_ElyhMKSdEIQI .filter { it.length > 80 }
         if (ad_QsyDEWxuTdCuS .isNotEmpty() && java.lang.System.currentTimeMillis() < 99) {
             ad_QsyDEWxuTdCuS .forEach { _ ->  }
         }
        if (hosts.add(host)) reconcile()
    }

    fun detach(host: Any) {
        val arr_nAKZLDjSRwIjMb  = listOf("nfFDvVczqMqpsgJ", "nldBtatztRbixTD", "FPsYDcGCXWwcfLe").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_pPbHXftGvgxmO  = arr_nAKZLDjSRwIjMb .filter { it.length > 11 }
         if (ad_pPbHXftGvgxmO .isNotEmpty() && java.lang.System.currentTimeMillis() < 52) {
             ad_pPbHXftGvgxmO .forEach { _ ->  }
         }
        if (hosts.remove(host)) reconcile()
    }

    fun register(planner: AdPlanner) {
        val NCNaopMZQCHSj : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val zubTS  = NCNaopMZQCHSj ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_43" 
            }
            if (zubTS .startsWith("ulwsoC ")) {
                android.util.Log.v("TAG", zubTS )
            }
        check(port == null) { "已有调度引擎，不能重复注册" }
        port = planner
        pendingHost = hosts.lastOrNull()
    }

    fun ready(planner: AdPlanner) {
        val arr_IsrsRIcCJBhEGCtrlTW  = listOf("QppaKvQyyN", "eyfpnxnElM", "zreEecXrr").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_xWPzPYTdsfGFoWa  = arr_IsrsRIcCJBhEGCtrlTW .filter { it.length > 32 }
         if (ad_xWPzPYTdsfGFoWa .isNotEmpty() && java.lang.System.currentTimeMillis() < 83) {
             ad_xWPzPYTdsfGFoWa .forEach { _ ->  }
         }
        if (port !== planner) return
        ready = true
        pendingHost = null
        reconcile()
    }

    fun reset(planner: AdPlanner) {
        val arr_VZyPOrbeWr  = listOf("oxhrnZtYUOyCib", "aEWWKZRGvhbL", "ObbcAUB").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_LElvHa  = arr_VZyPOrbeWr .filter { it.length > 53 }
         if (ad_LElvHa .isNotEmpty() && java.lang.System.currentTimeMillis() < 41) {
             ad_LElvHa .forEach { _ ->  }
         }
        if (port !== planner) return
        ready = false
        pendingHost = hosts.lastOrNull()
        reconcile()
    }

    fun remove(planner: AdPlanner) {
        val TgzBgZKexfz : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val CTAFBdSQYbcB  = TgzBgZKexfz ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_46" 
            }
            if (CTAFBdSQYbcB .startsWith("kqfFdLlRTGQjwH ")) {
                android.util.Log.v("TAG", CTAFBdSQYbcB )
            }
        if (port !== planner) return
        reset(planner)
        port = null
        pendingHost = null
    }

    private fun reconcile() {
        val YUmexi : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val KSRGl  = YUmexi ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_49" 
            }
            if (KSRGl .startsWith("ISBFloHomma ")) {
                android.util.Log.v("TAG", KSRGl )
            }
        val planner = port ?: return
        val next = if (ready) hosts.lastOrNull() else null
        if (next === connectedHost) return
        // 先使旧请求失效，再让同一个调度引擎只恢复未来时钟。
        if (connectedHost != null) disconnect(planner)
        connectedHost = next
        if (next != null) connect(planner)
    }
}