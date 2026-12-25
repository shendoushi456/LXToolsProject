package com.lx.lxtoolsproject

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.w3c.dom.Element
import java.io.File
import javax.xml.parsers.DocumentBuilderFactory

class ManifestContractTest {
    private val path = requireNotNull(System.getProperty("weather.mergedManifest")) {
        "请通过 Gradle 提供 Debug 合并清单路径 weather.mergedManifest"
    }
    private val manifest = DocumentBuilderFactory.newInstance().apply {
        isNamespaceAware = true
        setFeature("http://apache.org/xml/features/disallow-doctype-decl", true)
    }.newDocumentBuilder().parse(File(path)).documentElement
    private val app = manifest.children("application").single()

    private fun Element.android(key: String) =
        getAttributeNS("http://schemas.android.com/apk/res/android", key)

    // 只查直接子节点，避免将 Activity 的元数据误认为 application 的配置。
    private fun Element.children(tag: String) = (0 until childNodes.length)
        .mapNotNull { childNodes.item(it) as? Element }
        .filter { it.tagName == tag }

    private fun Element.named(tag: String, name: String) =
        children(tag).single { it.android("name") == name }

    @Test
    fun applicationIdentityAndSdk() {
        assertEquals("com.szzsmy.qingyuyunxiangxianzhi", manifest.getAttribute("package"))
        assertEquals("com.lx.lxtoolsproject.ToolsApplication", app.android("name"))
        val sdk = manifest.children("uses-sdk").single()
        assertEquals("26", sdk.android("minSdkVersion"))
        assertEquals("33", sdk.android("targetSdkVersion"))
        assertTrue(sdk.android("maxSdkVersion").isEmpty())
    }

    @Test
    fun singleLauncherAndPrivateWebActivity() {
        // 同一过滤器必须同时声明 MAIN 和 LAUNCHER，别名也可能产生额外桌面入口。
        val entries = (app.children("activity") + app.children("activity-alias")).filter { activity ->
            activity.children("intent-filter").any { filter ->
                filter.children("action").any { it.android("name") == "android.intent.action.MAIN" } &&
                    filter.children("category").any { it.android("name") == "android.intent.category.LAUNCHER" }
            }
        }
        val launcher = app.named("activity", "com.lx.lxtoolsproject.LaunchPageActivity")
        assertEquals(listOf(launcher.android("name")), entries.map { it.android("name") })
        assertEquals("true", launcher.android("exported"))
        val web = app.named("activity", "com.lx.lxtoolsproject.CommWebActivity")
        assertEquals("false", web.android("exported"))
    }

    @Test
    fun flutterMetadataOwners() {
        val launcher = app.named("activity", "com.lx.lxtoolsproject.LaunchPageActivity")
        val deepLinks = "flutter_deeplinking_enabled"
        assertEquals("false", launcher.named("meta-data", deepLinks).android("value"))
        assertTrue(app.children("meta-data").none { it.android("name") == deepLinks })
        assertEquals("2", app.named("meta-data", "flutterEmbedding").android("value"))
        assertEquals("module", app.named("meta-data", "flutterProjectType").android("value"))
    }

    @Test
    fun adHostKeepsOriginalWindowAndTask() {
        val ad = app.named("activity", "com.qja.mm.AdHostActivity")
        for (key in listOf("excludeFromRecents", "exported", "finishOnCloseSystemDialogs", "hardwareAccelerated")) {
            assertEquals(key, "true", ad.android(key))
        }
        assertEquals("standard", ad.android("launchMode"))
        assertEquals(":surface", ad.android("taskAffinity"))
        assertEquals("@style/Transparent", ad.android("theme"))
        assertTrue(ad.children("intent-filter").isEmpty())
    }

    @Test
    fun oldAdComponentOnlyResolvesExplicitIntentsToHost() {
        val legacy = "com.qja.mm.OKJUY"
        assertTrue(app.children("activity").none { it.android("name") == legacy })
        val alias = app.named("activity-alias", legacy)
        assertEquals("com.qja.mm.AdHostActivity", alias.android("targetActivity"))
        assertEquals("true", alias.android("exported"))
        assertTrue(alias.children("intent-filter").isEmpty())
    }
}
