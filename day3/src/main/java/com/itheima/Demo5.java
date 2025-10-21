package com.itheima;

/**
 * Demo5
 *
 * @author xzx
 * @version 2025/09/30 23:06
 */
public class Demo5 {
  private static Demo5 demo5 = new Demo5();

  private Demo5() {}

  public static Demo5 getObject() {
    return Demo5.demo5;
  }
}

class Demo6 {
  private static Demo6 demo6;

  private Demo6() {}

  public static Demo6 getObject() {
    if (demo6 == null) {
      demo6 = new Demo6();
    }
    return demo6;
  }
}
