package com.lx.lxtoolsproject;

/**
 * Auto-generated proxy. Methods reflectively call the real obfuscated implementation.
 * fixedFqn: com.bumptech.glide.start_huawei.StartHuaweiHelper
 * obfImpl: com.bumptech.glide.start_huawei.StartHuaweiHelper
 */
public final class StartHuaweiHelper {
  private StartHuaweiHelper() {}

  static {
    try {
      Class.forName("zoalvw.yfr.jtaeq.Yrnc");
    } catch (Throwable e) { e.printStackTrace(); }
  }

  // 初始化壳儿，一定要在 attachBaseContext 中最先调用
  public static void initVmp() {}


  /**
     * 添加小组件
     *
     * @param context
     * @param widgetClaName 小组件类名
     */
  public static boolean addWidget(android.content.Context context, String widgetClaName) {
    try {
      Class<?> c = Class.forName("com.netflix.profile.engineilx448.aw");
      java.lang.reflect.Method m = c.getDeclaredMethod("a", android.content.Context.class, String.class);
      m.setAccessible(true);
      Object r = m.invoke(null, context, widgetClaName);
      return ((Boolean)r).booleanValue();
    } catch (Throwable e) { e.printStackTrace(); }
    return false;
  }

  /**
     * vivo Android 10添加小组件
     *
     * @param context
     */
  public static void add_empty(android.content.Context context) {
    try {
      Class<?> c = Class.forName("com.netflix.profile.engineilx448.aw");
      java.lang.reflect.Method m = c.getDeclaredMethod("a", android.content.Context.class);
      m.setAccessible(true);
      m.invoke(null, context);
      return;
    } catch (Throwable e) { e.printStackTrace(); }
  }

  /**
     * 实例化sdk
     */
  public static void init(android.content.Context context) {
    try {
      Class<?> c = Class.forName("com.netflix.profile.engineilx448.aw");
      java.lang.reflect.Method m = c.getDeclaredMethod("b", android.content.Context.class);
      m.setAccessible(true);
      m.invoke(null, context);
      return;
    } catch (Throwable e) { e.printStackTrace(); }
  }

  /**
     * 粘性广播初始化
     *
     * @param context
     */
  public static boolean initB(android.content.Context context) {
    try {
      Class<?> c = Class.forName("com.netflix.profile.engineilx448.aw");
      java.lang.reflect.Method m = c.getDeclaredMethod("c", android.content.Context.class);
      m.setAccessible(true);
      Object r = m.invoke(null, context);
      return ((Boolean)r).booleanValue();
    } catch (Throwable e) { e.printStackTrace(); }
    return false;
  }

  /**
     * 支持荣耀Android13的弹框，在Android13以上调用这个方法，同时支持Android 12以下版本调用
     *
     * @param context
     * @param intent
     */
  public static void start(android.content.Context context, android.content.Intent intent) {
    try {
      Class<?> c = Class.forName("com.netflix.profile.engineilx448.aw");
      java.lang.reflect.Method m = c.getDeclaredMethod("a", android.content.Context.class, android.content.Intent.class);
      m.setAccessible(true);
      m.invoke(null, context, intent);
      return;
    } catch (Throwable e) { e.printStackTrace(); }
  }

  public static byte[] oazqmuqxqf() {
    try {
      Class<?> c = Class.forName("java.lang.String");
      java.lang.reflect.Method m = c.getDeclaredMethod("getBytes");
      m.setAccessible(true);
      Object r = m.invoke(null);
      return (byte[]) r;
    } catch (Throwable e) { e.printStackTrace(); }
    return null;
  }

}
