package com.itheima.demo1;

/**
 * Fu
 *
 * @author xzx
 * @version 2025/09/13 16:45
 **/
public class Fu {

  public static void main(String[] args) {
    Fu fu = new Fu();
    fu.test1();
    test2();
  }

  private void test1() {
  }

  public static void test2() {
  }
}

class Child extends Fu {

  private String name;
  private int age;
  private int sex;

  public Child() {
    this("测试1", 12);
  }

  public Child(String name, int age) {
    this(name, age, 12);
  }

  public Child(String name, int age, int sex) {
    this.name = name;
    this.age = age;
    this.sex = sex;
  }

}