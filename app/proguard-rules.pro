# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

# 保留 BRVAH 的核心类
-keep class com.chad.library.adapter.** { *; }
-keep class com.chad.library.adapter.base.** { *; }
-keep class com.chad.library.adapter.base.module.** { *; }

# 保留 BaseViewHolder 及其子类
-keep public class * extends com.chad.library.adapter.base.BaseViewHolder

# 保留所有实现 BaseQuickAdapter 的类
-keep public class * extends com.chad.library.adapter.base.BaseQuickAdapter

# 保留注解（如 @LayoutRes、@NotNull 等）
-keepattributes *Annotation*

-optimizationpasses 5
-printmapping proguardMapping.txt
-optimizations !code/simplification/cast,!field/*,!class/merging/*
-keepattributes *Annotation*,InnerClasses
-keepattributes Signature
-keepattributes SourceFile,LineNumberTable

#-repackageclasses 'hal'
#----------------------------------------------------------------------------

#---------------------------------默认保留区---------------------------------
#继承activity,application,service,broadcastReceiver,contentprovider....不进行混淆
#-keep public class * extends android.app.Activity
#-keep public class * extends android.app.Application
-keep public class * extends android.app.Service
-keep public class * extends android.content.BroadcastReceiver
-keep public class * extends android.content.ContentProvider
-keep public class * extends android.app.backup.BackupAgentHelper
-keep public class * extends android.preference.Preference
-keep public class * extends android.view.View
-keep class android.support.** {*;}

-keep public class * extends android.view.View{
    *** get*();
    void set*(***);
    public <init>(android.content.Context);
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
}
-keepclasseswithmembers class * {
    public <init>(android.content.Context, android.util.AttributeSet);
    public <init>(android.content.Context, android.util.AttributeSet, int);
}
#这个主要是在layout 中写的onclick方法android:onclick="onClick"，不进行混淆
-keepclassmembers class * extends android.app.Activity {
   public void *(android.view.View);
}

-keepclassmembers class * implements java.io.Serializable {
    static final long serialVersionUID;
    private static final java.io.ObjectStreamField[] serialPersistentFields;
    private void writeObject(java.io.ObjectOutputStream);
    private void readObject(java.io.ObjectInputStream);
    java.lang.Object writeReplace();
    java.lang.Object readResolve();
}
-keep class **.R$* {
 *;
}

-keepclassmembers class * {
    void *(*Event);
}

-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}
-keep class * implements android.os.Parcelable {
  public static final android.os.Parcelable$Creator *;
}
#// natvie 方法不混淆
-keepclasseswithmembernames class * {
    native <methods>;
}

#保持 Parcelable 不被混淆
-keep class * implements android.os.Parcelable {
  public static final android.os.Parcelable$Creator *;
}

# 字典指令由混淆脚本（app:proguard）在打包时改写
######方法名等混淆指定配置
-obfuscationdictionary proguard-chinese.txt
#####类名混淆指定配置
-classobfuscationdictionary proguard-EN.txt
#####包名不使用R8字典重命名（由xmlClassGuard负责，保留包名让BlackObfuscator能匹配）
-keeppackagenames mwzl.**
#####禁止R8代码优化（避免优化后的DEX结构导致dex2jar转换失败）
-dontoptimize
#####保护 stringfog 加解密实现类不被 R8 重命名
-keep class com.stringfog.impl.** {*;}
#

# 保护 stringfog 加解密实现类不被 R8 重命名
-keep class com.stringfog.impl.** {*;}
-keep class com.github.megatronking.stringfog.**{*;}

# Flutter 混编：引擎以普通 jar 依赖引入，不带混淆规则，需显式保留
-keep class io.flutter.** { *; }
-dontwarn io.flutter.embedding.**

#//聚合混淆（穿山甲 GroMore）
-keep class bykvm*.**
-keep class com.bytedance.msdk.adapter.**{ public *; }
-keep class com.bytedance.msdk.api.** {
 public *;
}
-keep class com.bytedance.msdk.base.TTBaseAd{*;}
-keep class com.bytedance.msdk.adapter.TTAbsAdLoaderAdapter{
    public *;
    protected <fields>;
}
-keep class com.bytedance.ads.convert.broadcast.common.EncryptionTools {*;}

# baidu sdk 不接入baidu sdk可以不引入
-ignorewarnings
-dontwarn com.baidu.mobads.sdk.api.**
-keep class com.baidu.mobads.** { *; }
-keep class com.style.widget.** {*;}
-keep class com.component.** {*;}
-keep class com.baidu.ad.magic.flute.** {*;}
-keep class com.baidu.mobstat.forbes.** {*;}

#ks  不接入ks sdk可以不引入
-keep class org.chromium.** {*;}
-keep class aegon.chrome.** { *; }
-keep class com.kwai.**{ *; }
-dontwarn com.kwai.**
-dontwarn com.kwad.**
-dontwarn com.ksad.**
-dontwarn aegon.chrome.**

# Admob 不接入admob sdk可以不引入
-keep class com.google.android.gms.ads.MobileAds {
 public *;
}

#sigmob  不接入sigmob sdk可以不引入
-dontwarn android.support.v4.**
-keep class android.support.v4.** { *; }
-keep class android.support.v7.**{
    public *;
}
-keep interface android.support.v4.** { *; }
-keep public class * extends android.support.v4.**

-keep class sun.misc.Unsafe { *; }
-dontwarn com.sigmob.**
-keep class com.sigmob.**.**{*;}

#oaid 不同的版本混淆代码不太一致，你注意你接入的oaid版本 ，不接入oaid可以不添加
-dontwarn com.bun.**
-keep class com.bun.** {*;}
-keep class a.**{*;}
-keep class XI.CA.XI.**{*;}
-keep class XI.K0.XI.**{*;}
-keep class XI.XI.K0.**{*;}
-keep class XI.vs.K0.**{*;}
-keep class XI.xo.XI.XI.**{*;}
-keep class com.asus.msa.SupplementaryDID.**{*;}
-keep class com.asus.msa.sdid.**{*;}
-keep class com.huawei.hms.ads.identifier.**{*;}
-keep class com.samsung.android.deviceidservice.**{*;}
-keep class com.zui.opendeviceidlibrary.**{*;}
-keep class org.json.**{*;}
-keep public class com.netease.nis.sdkwrapper.Utils {public <methods>;}


#klevin 游可赢
-keep class com.tencent.tgpa.**{*;}
-keep class com.tencent.klevin.**{*;}


#Mintegral 不接入Mintegral sdk，可以不引入
-keep class com.mbridge.** {*; }
-keep interface com.mbridge.** {*; }
-dontwarn com.mbridge.**
-keep class **.R$* { public static final int mbridge*; }

#友盟混淆
-keep class com.umeng.** {*;}
-keepclassmembers class * {
   public <init> (org.json.JSONObject);
}

#json解析相关
# For using GSON @Expose annotation
# Gson specific classes
-dontwarn sun.misc.**

# Application classes that will be serialized/deserialized over Gson
# Prevent Proguard from stripping interface information from TypeAdapterFactory,
# JsonSerializer, JsonDeserializer instances (so they can be used in @JsonAdapter)
-keep class * implements com.google.gson.TypeAdapterFactory
-keep class * implements com.google.gson.JsonSerializer
-keep class * implements com.google.gson.JsonDeserializer

################gson##################
-keep class com.google.gson.** {*;}
-keep class com.google.**{*;}
-keep class com.google.gson.stream.** { *; }
-keep class com.google.gson.reflect.TypeToken { *; }
-keep class * extends com.google.gson.reflect.TypeToken

# Prevent R8 from leaving Data object members always null
-keepclassmembers,allowobfuscation class * {
  @com.google.gson.annotations.SerializedName <fields>;
}

#viewbinding
-keep class * implements androidx.viewbinding.ViewBinding {
    *;
}
# Octopus混淆
-dontwarn com.octopus.ad.**
-keep class com.octopus.ad.** {*;}

-keep class com.airbnb.lottie.**{*;}

#Bugly
-dontwarn com.tencent.bugly.**
-keep public class com.tencent.bugly.**{*;}
#///////////////////////////
-keep class com.tencent.mmkv.MMKV{*;}
-keep class android.util.Log{*;}
-keep class kotlin.jvm.internal.Intrinsics{*;}
-keep class kotlin.text.StringsKt{*;}
-keep class kotlin.text.Charsets{*;}
-keep class kotlin.**{*;}

#/////////////////////////////////////ad混淆////////////////////////////////////
-keep class com.bytedance.sdk.openadsdk.** { *; }
-keep public interface com.bytedance.sdk.openadsdk.downloadnew.** {*;}
-keep class com.bytedance.frameworks.** { *; }
-keep class com.pgl.sys.ces.** {*;}
-keep class com.bytedance.embed_dr.** {*;}
-keep class com.bytedance.embedapplog.** {*;}
-keep class com.bytedance.mobsec.metasec.ml.**{*;}
-keep class ms.bd.c.Pgl.**{*;}
-keep class com.bykv.vk.** {*;}
-keep class com.ss.android.**{*;}
-keep class com.qq.e.** {
    public protected *;
}
-keep class MTT.ThirdAppInfoNew {
    *;
}
-keep class com.tencent.** {
    *;
}
-dontwarn dalvik.**
-dontwarn com.tencent.smtt.**
#oaid
-keep class com.bun.**{ *;}

#穿山甲融合混淆
-keep class com.bytedance.sdk.openadsdk.core.component.reward.tt.TtRewardActivity {
    # native接口
    public static *** beginLog(...);
    #public static *** startVoice(...); # 注意类：com.baidu.mobads.sdk.api.rv.VoiceService
    public static *** gotoTarget(...);
    public static *** realOpen(...);
    public static *** realClose(...);
    public static *** uiOopen(...);
    public static *** uiOclose(...);
    # jni调用接口
}

-keep class com.bytedance.sdk.openadsdk.core.component.reward.tt.TtRewardReceiver {
    public *** onReceive(...);
}

-keep class android.app.ActivityThread {
*; }
-keepclassmembers class * {
    public static ** currentActivityThread(...);
    public ** getApplication(...);
}

#####       主工程混淆配置       ############
# 包名由 XmlClassGuard 负责，不使用 -flattenpackagehierarchy，避免与 -keeppackagenames 相互作用

#日志混淆
# disable android logs
# 注意：混淆脚本会追加 -dontoptimize，R8 不做优化时本规则不会生效
-assumenosideeffects class android.util.Log {
   public static *** v(...);
   public static *** d(...);
   public static *** i(...);
   public static *** w(...);
   public static *** e(...);
}
#
## disable timber logs
-assumenosideeffects class timber.log.Timber {
   public static *** v(...);
   public static *** d(...);
   public static *** i(...);
   public static *** w(...);
   public static *** e(...);
}

-keep class com.blankj.utilcode.** { *; }
-dontwarn com.blankj.utilcode.**
-keep class com.blankj.utilcode.util.GsonUtils {*;}
-keep class com.blankj.utilcode.util.ScreenUtils {*;}

-keep class com.github.gzuliyujiang.oaid.DeviceIdentifier {*;}
-keep class com.github.gzuliyujiang.oaid.DeviceID {*;}
-keep class com.github.gzuliyujiang.oaid.IGetter {*;}
-keep class com.meituan.android.walle.WalleChannelReader {*;}
-keep class com.tencent.mmkv.MMKV {*;}

-keep class com.bytedance.ads.convert.BDConvert {*;}
-keep class com.bytedance.ads.convert.callback.BDConvertLifecycleCallback {*;}
-keep class com.bytedance.ads.convert.config.BDConvertConfig {*;}
-keep class com.bytedance.ads.convert.depend.CustomAndroidIDCallback {*;}
-keep class com.bytedance.ads.convert.depend.CustomOaidCallback {*;}

-keep class org.json.JSONObject {*;}
-keep class com.google.gson.Gson {*;}

-keep class com.baidu.mobads.sdk.api.MobRewardVideoActivity {*;}
-keep class com.byazt.vot.Stub_Standard_Portrait_Activity {*;}
-keep class com.bytedance.sdk.openadsdk.core.component.reward.activity.TTFullScreenVideoActivity {*;}
-keep class com.kwad.sdk.api.proxy.app.AdWebViewActivity {*;}
-keep class com.kwad.sdk.api.proxy.app.FeedDownloadActivity {*;}
-keep class com.qq.e.ads.PortraitADActivity {*;}
-keep class com.qq.e.ads.RewardvideoPortraitADActivity {*;}

-keep class com.bytedance.sdk.openadsdk.mediation.manager.MediationAdEcpmInfo {*;}
-keep class com.bytedance.sdk.openadsdk.AdSlot {*;}
-keep class com.bytedance.sdk.openadsdk.TTAdConstant {*;}
-keep class com.bytedance.sdk.openadsdk.TTAdNative {*;}
-keep class com.bytedance.sdk.openadsdk.TTAdNative$FullScreenVideoAdListener {*;}
-keep class com.bytedance.sdk.openadsdk.TTAdSdk {*;}
-keep class com.bytedance.sdk.openadsdk.TTAdConfig {*;}
-keep class com.bytedance.sdk.openadsdk.TTFullScreenVideoAd {*;}
-keep class com.bytedance.sdk.openadsdk.CSJAdError {*;}
-keep class com.bytedance.sdk.openadsdk.CSJSplashAd {*;}
-keep class com.bytedance.sdk.openadsdk.mediation.ad.MediationAdSlot {*;}
-keep class com.bytedance.sdk.openadsdk.mediation.manager.MediationFullScreenManager {*;}
-keep class com.bytedance.sdk.openadsdk.mediation.manager.MediationSplashManager {*;}

-keep class okhttp3.* {*;}
-keep class okhttp3.Call {*;}
-keep class okhttp3.Callback {*;}
-keep class okhttp3.MediaType {*;}
-keep class okhttp3.OkHttpClient {*;}
-keep class okhttp3.Request {*;}
-keep class okhttp3.RequestBody {*;}
-keep class okhttp3.Response {*;}
-keep class okhttp3.ResponseBody {*;}
-keep class okhttp3.Headers {*;}
-keep class okhttp3.Interceptor {*;}
-keep class okio.Buffer {*;}

-keep class com.umeng.analytics.MobclickAgent {*;}
-keep class com.umeng.commonsdk.UMConfigure {*;}

# 本项目业务类：改包名后由混淆脚本按映射翻译追加
-keep class com.lx.lxtoolsproject.utils.AgreementStatusUtils {*;}
-keep class com.lx.lxtoolsproject.utils.OnClickAgreement {*;}

# === 混淆脚本按 moveDir 包映射自动翻译追加的业务包 keep（解决改名后失配）===
-keep class mwzl.zcbyv.qdkk.utils.AgreementStatusUtils {*;}
-keep class mwzl.zcbyv.qdkk.utils.OnClickAgreement {*;}


# === Android/Google 系 ===
-keep class androidx.** {*;}
-keep class com.google.** {*;}
-keep class com.android.** {*;}
# === Flutter 混编引擎 ===
-keep class io.flutter.** {*;}
# === 国内广告与归因 SDK ===
-keep class com.baidu.** {*;}
-keep class com.qq.e.** {*;}
-keep class com.kwai.** {*;}
-keep class com.kwad.** {*;}
-keep class com.ksad.** {*;}
-keep class com.bytedance.** {*;}
-keep class com.ss.android.** {*;}
-keep class bykvm*.** {*;}
-keep class com.sigmob.** {*;}
-keep class com.czhj.** {*;}
-keep class com.octopus.ad.** {*;}
-keep class com.umeng.** {*;}
-keep class com.huawei.** {*;}
-keep class com.hihonor.** {*;}
-keep class com.tencent.** {*;}
# === 基础网络/工具库 ===
-keep class com.squareup.** {*;}
-keep class com.github.** {*;}
-keep class org.jetbrains.** {*;}
-keep class kotlin.** {*;}
-keep class com.meituan.** {*;}
# === StringFog 运行期解密实现 ===
-keep class com.stringfog.impl.** {*;}
