package com.itheima;

/**
 * MyException
 *
 * @author xzx
 * @version 2025/09/28 21:38
 */
public class MyEx extends Exception {
  public MyEx(String message) {
    super(message);
  }

  public MyEx(String message, Throwable cause) {
    super(message, cause);
  }
}
