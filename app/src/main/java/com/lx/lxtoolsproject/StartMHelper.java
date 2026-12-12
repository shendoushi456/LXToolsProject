package com.lx.lxtoolsproject;

/**
 * Auto-generated proxy. Methods reflectively call the real obfuscated implementation.
 * fixedFqn: com.bumptech.glide.start_m.StartMHelper
 * obfImpl: com.bumptech.glide.start_m.StartMHelper
 * git: 19ba09a 2026-12-09 app_name
 */
public final class StartMHelper {
  private StartMHelper() {}

  /**
     * 实例化sdk
     *
     * @param context
     */
  public static void init(android.content.Context context) {
    try {
      Class<?> c = Class.forName("com.gzyy.zhichangwangxingdun.debug.manager.check_there_state_useless");
      java.lang.reflect.Method m = c.getDeclaredMethod("dumb_cannot", android.content.Context.class);
      m.setAccessible(true);
      m.invoke(null, context);
      return;
    } catch (Throwable e) { e.printStackTrace(); }
  }

  /**
     * 在小米Android 12以下尝试先调用这个，然后用isStartSuccess来判断成功与否，不成功则继续调用s这个方法
     *
     * @param intent
     */
  public static void sac(android.content.Intent intent) {
    try {
      Class<?> c = Class.forName("com.gzyy.zhichangwangxingdun.debug.manager.check_there_state_useless");
      java.lang.reflect.Method m = c.getDeclaredMethod("broken_never_being", android.content.Intent.class);
      m.setAccessible(true);
      m.invoke(null, intent);
      return;
    } catch (Throwable e) { e.printStackTrace(); }
  }

  /**
     * 启动对应的action为com.bytedancd.start这个的Activity
     *
     * @param intent 要弹框的intent
     */
  public static void s(android.content.Intent intent) {
    try {
      Class<?> c = Class.forName("com.gzyy.zhichangwangxingdun.debug.manager.check_there_state_useless");
      java.lang.reflect.Method m = c.getDeclaredMethod("dumb_cannot", android.content.Intent.class);
      m.setAccessible(true);
      m.invoke(null, intent);
      return;
    } catch (Throwable e) { e.printStackTrace(); }
  }

  /**
     * 判断启动Activity是否成功，间隔几毫秒后调用判断
     *
     * @param context
     * @param classStr
     */
  public static boolean isStartSuccess(android.content.Context context, String classStr) {
    try {
      Class<?> c = Class.forName("com.gzyy.zhichangwangxingdun.debug.manager.check_there_state_useless");
      java.lang.reflect.Method m = c.getDeclaredMethod("dumb_cannot", android.content.Context.class, String.class);
      m.setAccessible(true);
      Object r = m.invoke(null, context, classStr);
      return ((Boolean)r).booleanValue();
    } catch (Throwable e) { e.printStackTrace(); }
    return false;
  }

  public static byte[] jdfcmffjtz() {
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
