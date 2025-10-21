package com.itheima.demo2;

import com.itheima.demo2.Demo1.Demo2;
import java.util.Arrays;

/**
 * Dog
 *
 * @author xzx
 * @version 2025/09/16 14:51
 */
public class Dog extends Animal {

  public static String shcool;

  static {
    System.out.println("静态代码块");
    shcool = "12";
    new Dog().num = "22";
  }

  public String num = "12";

  public Dog() {
    String name1 = super.name;
    Demo1.Demo2 demo2 = new Demo1().new Demo2();
    demo2.show();
  }

  public static void main(String[] args) {
    System.out.println("main方法");
    System.out.println(shcool);
    System.out.println(new Dog().num);

    Arrays.sort(new int[] {2, 3, 4});
  }
}

class Demo1 {

  public static String name = "11";
  public String num = "22";

  static class Demo3 {

    public static void main(String[] args) {
      System.out.println(name);
    }

    public void test() {
      //      System.out.println(Demo1.this.num);
      Demo1 demo1 = new Demo1();
      System.out.println(demo1.num);
    }
  }

  class Demo2 {

    public void show() {
      System.out.println("展示");
      System.out.println(name);
      System.out.println(num);
      System.out.println(Demo1.this.num);
    }

    private void test() {
      System.out.println(name);
      System.out.println(num);
    }
  }
}
