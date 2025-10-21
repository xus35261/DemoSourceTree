package com.itheima;

/**
 * Demo6
 *
 * @author xzx
 * @version 2025/09/30 23:11
 */
public class Demo7 {
  private static Demo7 demo7;

  private Demo7() {}

  public static Demo7 getObject() {
    if (demo7 == null) {
      demo7 = new Demo7();
    }
    return demo7;
  }
}

class Demo8 {
  private static Demo8 demo8 = new Demo8();

  private Demo8() {}

  public static Demo8 getObject() {
    return demo8;
  }
}
