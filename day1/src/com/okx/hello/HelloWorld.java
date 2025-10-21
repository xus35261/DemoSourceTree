package com.okx.hello;

import java.util.Arrays;
import java.util.Random;

/**
 * HelloWorld
 *
 * @author xzx
 * @version 2025/09/08 21:57
 */
public class HelloWorld {

  public static void main(String[] args) {
    System.out.println("你好");
    int sum = sum(12, 23);
    System.out.println(sum);
    char a = 'A';
    System.out.println(a + 1);
    print1();
  }

  //  定义一个求和的方法

  /**
   * @param a
   * @param b
   * @return
   */
  public static int sum(int a, int b) {
    return a + b;
  }

  static void print1() {
    System.out.println("测试1");
    System.out.println("测试1");
    System.out.println("测试1");
    System.out.println("测试1");

    int[] ints = {1, 23, 4};
    String s = Arrays.toString(new String[] {"12", "122"});

    int random1 = (int) (Math.random() * 13);
    Random random = new Random();
    System.out.println(random1 + "随机数");
    System.out.println(random.nextInt(10) + " 随机数1");

    //  数据类型[] 数组名 = new 数据类型[长度];
    String[] strings = new String[9];
    //  strings 默认是 [null,null ...];
  }
}
