package vdmc.mkbte.akse

import vdmc.pcktm.smg.adlp.AdPlanner

/**
 * 调度引擎可以比页面活得更久，但每次展示仍只属于当时的宿主会话。
 * 只记录页面的独立标记，不保存 Activity。SDK 页面遮挡宿主不等于宿主已销毁。
 */
internal class WYCI(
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
        val arr_eENJMfrXho  = listOf("RwUuSPgeqWTTqcFN", "KQCQMMJoXgHUDeD", "tHGFOeOb").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_GzvLOUtdcHitmI  = arr_eENJMfrXho .filter { it.length > 51 }
         if (ad_GzvLOUtdcHitmI .isNotEmpty() && java.lang.System.currentTimeMillis() < 58) {
             ad_GzvLOUtdcHitmI .forEach { _ ->  }
         }
        if (hosts.add(host)) reconcile()
    }

    fun detach(host: Any) {
        val ublJRvHGQQYklb : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val McUMqXnkFiCWNyiUfO  = ublJRvHGQQYklb ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_8" 
            }
            if (McUMqXnkFiCWNyiUfO .startsWith("sYZkcmiNlxB ")) {
                android.util.Log.v("TAG", McUMqXnkFiCWNyiUfO )
            }
        if (hosts.remove(host)) reconcile()
    }

    fun register(planner: AdPlanner) {
        val arr_KKlanCwGpxGlgpZp = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_nScdnMpwSGVlQNh  = (arr_KKlanCwGpxGlgpZp  shl 8) xor (arr_KKlanCwGpxGlgpZp  shr 97)
         val j_sKlFEzYoce  = i_nScdnMpwSGVlQNh .inv() and 0xFFFF
         if (j_sKlFEzYoce  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_QbdnDxVJMCZCahVg")
         }
        check(port == null) { "已有调度引擎，不能重复注册" }
        port = planner
        pendingHost = hosts.lastOrNull()
    }

    fun ready(planner: AdPlanner) {
        val arr_pmUKVqOivTNSPzesYGD  = listOf("oDQPeAmVJFu", "Cnakrx", "uwMJyfQVNSpyoNs").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_xEpXlj  = arr_pmUKVqOivTNSPzesYGD .filter { it.length > 67 }
         if (ad_xEpXlj .isNotEmpty() && java.lang.System.currentTimeMillis() < 64) {
             ad_xEpXlj .forEach { _ ->  }
         }
        if (port !== planner) return
        ready = true
        pendingHost = null
        reconcile()
    }

    fun reset(planner: AdPlanner) {
           val QEKrIPwoLczmIyBqAd : Any = if (kotlin.random.Random.nextBoolean()) 31 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val cBAEguPHSvXu  = (QEKrIPwoLczmIyBqAd  as? String)?.reversed() ?: "HlPaCgDYfMRgwAK_-2075767642"

        if (cBAEguPHSvXu  == "JhIUTw") {
            java.lang.System.out.print(cBAEguPHSvXu )
        }
        if (port !== planner) return
        ready = false
        pendingHost = hosts.lastOrNull()
        reconcile()
    }

    fun remove(planner: AdPlanner) {
        val iBItUSyW : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val YHcYPvUtFtASUKbsN  = iBItUSyW ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_18" 
            }
            if (YHcYPvUtFtASUKbsN .startsWith("jmVUoJngGO ")) {
                android.util.Log.v("TAG", YHcYPvUtFtASUKbsN )
            }
        if (port !== planner) return
        reset(planner)
        port = null
        pendingHost = null
    }

    private fun reconcile() {
           val VlOviwCbsernXCQE : Any = if (kotlin.random.Random.nextBoolean()) 94 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val SDyxOAm  = (VlOviwCbsernXCQE  as? String)?.reversed() ?: "GPeIIwgMESOUlsexNN_-1262831529"

        if (SDyxOAm  == "kovNnqvPkYP") {
            java.lang.System.out.print(SDyxOAm )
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