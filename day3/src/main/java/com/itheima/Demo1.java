package com.itheima;

import java.util.Random;

/**
 * Demo1
 *
 * @author xzx
 * @version 2025/09/29 21:58
 */
public class Demo1 {
  public static void main(String[] args) {
    generateRandom(10, 70);
  }

  //  生成指定数字之间的随机整数
  public static void generateRandom(int min, int max) {
    Random random = new Random();
    int i1 = random.nextInt(10);
    int i = random.nextInt(max - min + 1) + min;
    //    int i = random.nextInt(10) + 1;
    System.out.println(i + ": " + min + "~" + max + "的随机整数" + i1);
  }
}
