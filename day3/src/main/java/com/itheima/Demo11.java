package com.itheima;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Consumer;

/**
 * Demo11
 *
 * @author xzx
 * @version 2025/10/01 23:28
 */
public class Demo11 {
  public static void main(String[] args) {
    ArrayList<String> list = new ArrayList<>();
    list.add("1");
    list.add("2");
    list.add("3");
    String s = list.get(1);
    Iterator<String> iterator = list.iterator();
    while (iterator.hasNext()) {
      String next = iterator.next();
      System.out.println(next);
    }

    for (String str : list) {
      System.out.println(str);
    }

    list.forEach(
        new Consumer<String>() {
          @Override
          public void accept(String s) {
            System.out.println(s);
          }
        });

    //    创建LinkedList
  }
}
