package com.itheima.demo3;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;

/**
 * Demo1
 *
 * @author xzx
 * @version 2025/10/20 00:07
 */
public class Demo1 {
  public static void main(String[] args) {
    Instant now = Instant.now();
    System.out.println(now);
    LocalDate now1 = LocalDate.now();
    System.out.println(now1);
    String s = new BigDecimal("0.1").add(new BigDecimal("0.2")).toString();
    System.out.println(s);
  }
}
