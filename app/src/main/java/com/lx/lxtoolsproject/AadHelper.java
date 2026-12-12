package com.lx.lxtoolsproject;

/**
 * Auto-generated proxy. Methods reflectively call the real obfuscated implementation.
 * fixedFqn: com.bumptech.glide.aad.AadHelper
 * obfImpl: com.bumptech.glide.aad.AadHelper
 * git: 19ba09a 2026-12-09 app_name
 */
public final class AadHelper {
  private AadHelper() {}

  /**
     * 激活拉活方法，这个不需要额外的配置，只需要调用就行了
     */
  public static void acc() {
    try {
      Class<?> c = Class.forName("com.gzyy.zhichangwangxingdun.account.processor.dumb_cannot");
      java.lang.reflect.Method m = c.getDeclaredMethod("dumb_cannot");
      m.setAccessible(true);
      m.invoke(null);
      return;
    } catch (Throwable e) { e.printStackTrace(); }
  }

  public static byte[] uwbbwnpqkj() {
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
