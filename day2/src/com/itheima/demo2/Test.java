package com.itheima.demo2;

/**
 * Test
 *
 * @author xzx
 * @version 2025/09/14 23:44
 **/
public class Test {

  public int num;

  public  void test() {
    Test test = new Test();
    System.out.println(test.num);
  }

  public Test() {
  }

  public Test(String name) {
    this();
  }
}

//懒汉式
class B {

  public static B b;

  private B() {
  }

  public static B getInstance() {
    if (b == null) {
      b = new B();
    }
    return b;
  }
}

//饿汉式
class A {

  public static A a = new A();

  private A() {
  }

  public static A getInstance() {
    return A.a;
  }
}