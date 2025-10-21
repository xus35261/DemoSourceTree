package com.itheima;

import com.itheima.Outher.Inner;

/**
 * Demo10
 *
 * @author xzx
 * @version 2025/09/30 23:39
 */
public class Demo10 {
  public static void main(String[] args) {
    Outher.Inner inner = new Outher().new Inner();
    People1.Student student = new People1.Student();

    int[] arr = {10, 20, 10};
    int[] arr1 = new int[9];
    arr1[0] = 10;
  }
}

// 20 / 0
class Outher {
  public String name;

  public class Inner {
    public String name;

    public Inner() {
      super();
      System.out.println("创建内部对象了");
      System.out.println(Outher.this);
    }

    public void test() {
      System.out.println("创建内部对象了");
      System.out.println(Outher.this);
    }
  }
}

class People1 {
  static class Student {
    public Student() {
      System.out.println("创建学生");
    }
  }
}
