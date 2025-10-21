package com.itheima;

/**
 * People
 *
 * @author xzx
 * @version 2025/09/30 12:12
 */
public class People {
  public static String address = "山东";
  public String userName = "父类";

  public People() {
    System.out.println("创建对象了");
  }

  static void load() {
    System.out.println("类加载了");
  }

  public void print() {
    System.out.println("打印数据");
  }
}

class Child extends People {
  public static String address = "青岛";

  public String userName = "子类";

  public static void main(String[] args) {
    new Child().demonstrateSuper();
    new Child().print();
  }

  public void demonstrateSuper() {
    System.out.println("=== super使用演示 ===");
    System.out.println("子类userName: " + userName);
    System.out.println("父类userName: " + super.userName);
  }

  @Override
  public void print() {
    //    super.print();
    System.out.println("子类打印数据了");
  }
}
