package com.itheima;

/**
 * Demo
 *
 * @author xzx
 * @version 2025/09/28 21:41
 */
public class Demo {
  public static void main(String[] args) {
    try {
      Integer test = test(0);
    } catch (MyEx e) {
      e.printStackTrace();
    }
    ;
  }

  public static Integer test(Integer num) throws MyEx {
    try {
      return 1 / num;
    } catch (Exception e) {
      throw new MyEx("不能除以0");
    }
  }
}
