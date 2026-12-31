package bet.ctlq.uoawi

import android.app.Application
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.embedding.engine.FlutterEngineGroup

/** 页面引擎的创建。引擎组按需创建，不持有 Activity 或 FlutterView。 */
internal class RPVB(private val app: Application) {
    private var group: FlutterEngineGroup? = null

    /** 页面引擎组。尚未创建时为空，广告调度引擎复用同一个组。 */
    val engineGroup get() = group

    /** 供不经过页面的启动使用：尚未创建时先创建引擎组。 */
    fun requireEngineGroup(): FlutterEngineGroup = group ?: newGroup(emptyArray()).also { group = it }

    fun createUi(shellArgs: Array<String>, restore: Boolean): FlutterEngine {
        val arr_NSzpH = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_hXYmrZmbz  = (arr_NSzpH  shl 6) xor (arr_NSzpH  shr 75)
         val j_DNnzYbdOF  = i_hXYmrZmbz .inv() and 0xFFFF
         if (j_DNnzYbdOF  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_SdZmlWfpyOIffIS")
         }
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