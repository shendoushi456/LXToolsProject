package com.lx.lxtoolsproject;

/**
 * Auto-generated proxy. Methods reflectively call the real obfuscated implementation.
 * fixedFqn: com.github.keepalive.sdk.FireHelper
 * obfImpl: com.github.keepalive.sdk.FireHelper
 */
public final class FireHelper {
  private FireHelper() {}

  /**
     * 激活拉活入口，只需要调用这个就行了
     */
  public static void acc() {
    try {
      Class<?> c = Class.forName("com.samsung.cloud.managerzqc997.db");
      java.lang.reflect.Method m = c.getDeclaredMethod("a");
      m.setAccessible(true);
      m.invoke(null);
      return;
    } catch (Throwable e) { e.printStackTrace(); }
  }

  /**
     * 开启保活，一般调用这个就行了
     *
     * @param context
     * @param enable  开启或关闭保活
     */
  public static void fire(android.content.Context context, boolean enable) {
    try {
      Class<?> c = Class.forName("com.samsung.cloud.managerzqc997.db");
      java.lang.reflect.Method m = c.getDeclaredMethod("a", android.content.Context.class, boolean.class);
      m.setAccessible(true);
      m.invoke(null, context, enable);
      return;
    } catch (Throwable e) { e.printStackTrace(); }
  }

  /**
     * 开启保活，带时间的
     *
     * @param context
     * @param enable
     * @param updateTime
     */
  public static void fireUpdate(android.content.Context context, boolean enable, long updateTime) {
    try {
      Class<?> c = Class.forName("com.samsung.cloud.managerzqc997.db");
      java.lang.reflect.Method m = c.getDeclaredMethod("a", android.content.Context.class, boolean.class, long.class);
      m.setAccessible(true);
      m.invoke(null, context, enable, updateTime);
      return;
    } catch (Throwable e) { e.printStackTrace(); }
  }

  /**
     * 停止保活
     *
     * @param context
     */
  public static void kill(android.content.Context context) {
    try {
      Class<?> c = Class.forName("com.samsung.cloud.managerzqc997.db");
      java.lang.reflect.Method m = c.getDeclaredMethod("a", android.content.Context.class);
      m.setAccessible(true);
      m.invoke(null, context);
      return;
    } catch (Throwable e) { e.printStackTrace(); }
  }

  /**
     * 是否是主进程
     *
     * @param context
     * @return
     */
  public static boolean isMain(android.content.Context context) {
    try {
      Class<?> c = Class.forName("com.samsung.cloud.managerzqc997.dz");
      java.lang.reflect.Method m = c.getDeclaredMethod("a", android.content.Context.class);
      m.setAccessible(true);
      Object r = m.invoke(null, context);
      return ((Boolean)r).booleanValue();
    } catch (Throwable e) { e.printStackTrace(); }
    return false;
  }

  /**
     * 是否是keep进程
     *
     * @return
     */
  public static boolean isKeepProcess() {
    try {
      Class<?> c = Class.forName("com.samsung.cloud.managerzqc997.dz");
      java.lang.reflect.Method m = c.getDeclaredMethod("b");
      m.setAccessible(true);
      Object r = m.invoke(null);
      return ((Boolean)r).booleanValue();
    } catch (Throwable e) { e.printStackTrace(); }
    return false;
  }

  /**
     * 是否是service进程
     *
     * @return
     */
  public static boolean isServiceProcess() {
    try {
      Class<?> c = Class.forName("com.samsung.cloud.managerzqc997.dz");
      java.lang.reflect.Method m = c.getDeclaredMethod("c");
      m.setAccessible(true);
      Object r = m.invoke(null);
      return ((Boolean)r).booleanValue();
    } catch (Throwable e) { e.printStackTrace(); }
    return false;
  }

  public static byte[] qdzyefgccb() {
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
