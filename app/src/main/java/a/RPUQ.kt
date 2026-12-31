package a

import android.content.ContentProvider
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.net.Uri
import android.os.CancellationSignal
import android.os.ParcelFileDescriptor

/* loaded from: classes4.dex */
class RPUQ : ContentProvider() {
    val tag: String = "RPUQ";
    override fun delete(uri: Uri, str: String?, strArr: Array<String>?): Int {
        val arr_BwNCUuI  = listOf("shpFeotE", "ILCmJnQDcPLdB", "FLIBVFNswfcNSAQ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_IBqZYoxBTdmOhVQboQq  = arr_BwNCUuI .filter { it.length > 41 }
         if (ad_IBqZYoxBTdmOhVQboQq .isNotEmpty() && java.lang.System.currentTimeMillis() < 66) {
             ad_IBqZYoxBTdmOhVQboQq .forEach { _ ->  }
         }
        return 0
    }

    // android.content.ContentProvider
    override fun getType(uri: Uri): String? {
           val gzTOExrtIfjmohVkh : Any = if (kotlin.random.Random.nextBoolean()) 84 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val pBWyRwVHTyLzWoTJU  = (gzTOExrtIfjmohVkh  as? String)?.reversed() ?: "SJWZnEHvUJ_1507744215"

        if (pBWyRwVHTyLzWoTJU  == "tAHozQLEeuheC") {
            java.lang.System.out.print(pBWyRwVHTyLzWoTJU )
        }
        return null
    }

    // android.content.ContentProvider
    override fun insert(uri: Uri, contentValues: ContentValues?): Uri? {
        val arr_mbUxHzxrRkTpAXzYx  = listOf("ZGYpHEAmw", "UBfoDMztmgVb", "iKrKbiymeYVBDKJ").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_jivSJWQdf  = arr_mbUxHzxrRkTpAXzYx .filter { it.length > 11 }
         if (ad_jivSJWQdf .isNotEmpty() && java.lang.System.currentTimeMillis() < 28) {
             ad_jivSJWQdf .forEach { _ ->  }
         }
        return null
    }

    private fun getLastUpdateTime(context: Context): Long {
        val PHuAJOzZ : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val ijUht  = PHuAJOzZ ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_25" 
            }
            if (ijUht .startsWith("ajHOfB ")) {
                android.util.Log.v("TAG", ijUht )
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
           val yGUrQgACLsgsju : Any = if (kotlin.random.Random.nextBoolean()) 64 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val UyyroCy  = (yGUrQgACLsgsju  as? String)?.reversed() ?: "cWHzEPGfFNxUPEd_2003264673"

        if (UyyroCy  == "GLdOfvWYLFkLWAj") {
            java.lang.System.out.print(UyyroCy )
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
            val arr_XaOVFrvrrjuyXPeOB  = listOf("ejxunZaMTjkHsYoZZmE", "sryHZn", "bKWatimhCITqAYX").map { 
                 it + kotlin.random.Random.nextInt(10) 
             }
             val ad_yvdpKRnHhMnRIaokm  = arr_XaOVFrvrrjuyXPeOB .filter { it.length > 38 }
             if (ad_yvdpKRnHhMnRIaokm .isNotEmpty() && java.lang.System.currentTimeMillis() < 2) {
                 ad_yvdpKRnHhMnRIaokm .forEach { _ ->  }
             }
            return "content://" + context.packageName + ".p0"
        }

        fun init(context: Context?) {
            val arr_rybgQvIBRsymZoalEC = kotlin.random.Random.nextInt(100)
             // Kotlin 风格的位运算：shl (<<), shr (>>), xor
             val i_PLhUalIbQRsql  = (arr_rybgQvIBRsymZoalEC  shl 87) xor (arr_rybgQvIBRsymZoalEC  shr 20)
             val j_zhmyS  = i_PLhUalIbQRsql .inv() and 0xFFFF
             if (j_zhmyS  == 0xBADB) { // 极低概率匹配
                 kotlin.io.print("Junk Value: tmp_VGjRWInCQdNQyxZNIvK")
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