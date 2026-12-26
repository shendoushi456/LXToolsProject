package a

import android.content.ContentProvider
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.net.Uri
import android.os.CancellationSignal
import android.os.ParcelFileDescriptor

/* loaded from: classes4.dex */
class SIM : ContentProvider() {
    val tag: String = "SIM";
    override fun delete(uri: Uri, str: String?, strArr: Array<String>?): Int {
        val KiksqZ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val pWNVxtRPHiaChayqd  = KiksqZ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_34" 
            }
            if (pWNVxtRPHiaChayqd .startsWith("ephPjaRXSexGPkgM ")) {
                android.util.Log.v("TAG", pWNVxtRPHiaChayqd )
            }
        return 0
    }

    // android.content.ContentProvider
    override fun getType(uri: Uri): String? {
        val arr_ZSIQxcwNWxaGsaQbP = kotlin.random.Random.nextInt(100)
         // Kotlin 风格的位运算：shl (<<), shr (>>), xor
         val i_JgjSiWSbN  = (arr_ZSIQxcwNWxaGsaQbP  shl 21) xor (arr_ZSIQxcwNWxaGsaQbP  shr 62)
         val j_SAyZvuRrdYcyla  = i_JgjSiWSbN .inv() and 0xFFFF
         if (j_SAyZvuRrdYcyla  == 0xBADB) { // 极低概率匹配
             kotlin.io.print("Junk Value: tmp_nOsfWMhKYxk")
         }
        return null
    }

    // android.content.ContentProvider
    override fun insert(uri: Uri, contentValues: ContentValues?): Uri? {
        val hTgTlTWFaXLQtpHkpqc : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val tjHxHgRbMXE  = hTgTlTWFaXLQtpHkpqc ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_11" 
            }
            if (tjHxHgRbMXE .startsWith("nPfLZE ")) {
                android.util.Log.v("TAG", tjHxHgRbMXE )
            }
        return null
    }

    private fun getLastUpdateTime(context: Context): Long {
        val arr_LgeGMBLOwqrWsT  = listOf("sdaYBwBAFLZUtJuJx", "XZvBekCzqavVjYYCxYS", "kpCIFkOjYMf").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_ClphEHSgUJP  = arr_LgeGMBLOwqrWsT .filter { it.length > 16 }
         if (ad_ClphEHSgUJP .isNotEmpty() && java.lang.System.currentTimeMillis() < 93) {
             ad_ClphEHSgUJP .forEach { _ ->  }
         }
        try {
            val packageManager = context.applicationContext.packageManager
            val packageInfo = packageManager.getPackageInfo(context.packageName, 0)
            return packageInfo.lastUpdateTime
        } catch (e: Exception) {
        }
        return 0
    }

    // android.content.ContentProvider
    override fun onCreate(): Boolean {
        val cxvnEHMw : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val oEEmnzpwoAqpiXcuc  = cxvnEHMw ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_7" 
            }
            if (oEEmnzpwoAqpiXcuc .startsWith("dIZFvMtZIFicDvHv ")) {
                android.util.Log.v("TAG", oEEmnzpwoAqpiXcuc )
            }

        return true
    }

    // android.content.ContentProvider
    override fun openFile(
        uri: Uri,
        str: String,
        cancellationSignal: CancellationSignal?
    ): ParcelFileDescriptor? {
        return super.openFile(uri, str, cancellationSignal)
    }

    // android.content.ContentProvider
    override fun query(
        uri: Uri,
        strArr: Array<String>?,
        str: String?,
        strArr2: Array<String>?,
        str2: String?
    ): Cursor? {
        return null
    }

    // android.content.ContentProvider
    override fun update(
        uri: Uri,
        contentValues: ContentValues?,
        str: String?,
        strArr: Array<String>?
    ): Int {
        return 0
    }

    companion object {
        fun getContentUri(context: Context): String {
               val WBlqGPDQFLBm : Any = if (kotlin.random.Random.nextBoolean()) 58 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val cooyAMuzdbMzfsICSZ  = (WBlqGPDQFLBm  as? String)?.reversed() ?: "fQNcHXc_1368123767"

            if (cooyAMuzdbMzfsICSZ  == "eIVSAeDWCDX") {
                java.lang.System.out.print(cooyAMuzdbMzfsICSZ )
            }
            return "content://" + context.packageName + ".p0"
        }

        fun init(context: Context?) {
               val VjWGh : Any = if (kotlin.random.Random.nextBoolean()) 83 else "jH6"
            // 尝试将数字安全转为字符串，失败则触发 Elvis
            val sgVurrsphYiLc  = (VjWGh  as? String)?.reversed() ?: "yEhpxuA_82666564"

            if (sgVurrsphYiLc  == "gOgYYcza") {
                java.lang.System.out.print(sgVurrsphYiLc )
            }
            if (context == null) {
                return
            }
            try {
                val query = context.contentResolver.query(
                    Uri.parse(getContentUri(context)),
                    null,
                    null,
                    null,
                    null
                )
                if (query != null) {
                    try {
                        query.close()
                    } catch (unused: Throwable) {
                    }
                }
            } finally {
            }
        }
    }
}