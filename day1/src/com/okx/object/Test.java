package com.okx.object;

/**
 * Test
 *
 * @author xzx
 * @version 2025/09/11 22:57
 **/
public class Test {
  public static int age;
  public int num;

  public static void main(String[] args) {
    age = 12;
//    num = 12;
    Star star = new Star();
    star.name = "测试1";

    System.out.println(star.name);

    User user1 = new User();
    user1.name = "波妞";
    user1.yw = 223;
    user1.sx = 1.22;

    User user2 = new User();
    user2.name = "波仔";
    user2.yw = 98;
    user2.sx = 70;

    System.out.println(user1.name + ":" + user1.yw);
    System.out.println(user2.name + ":" + user2.yw);
  }

  public void test1(){
    age = 12;
    num = 2;
  }
}

class User {
  String name;
  double yw;
  double sx;
  //这是构造器，名称与类名相同，无返回值类型
  public User() {
  }
}

