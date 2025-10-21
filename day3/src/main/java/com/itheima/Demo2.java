package com.itheima;

/**
 * Demo2
 *
 * @author xzx
 * @version 2025/09/30 11:12
 */
public class Demo2 {

  //  无参数构造器 与类同名无返回值 创建对象的时候调用，可以用来初始化数据
  // 默认就有无参数构造器，但是如果只写了有参数构造器，没写无参数构造器，需要手动加一下无参构造器
  // this谁调用就指向谁， 用来解决同名变量的访问冲突
  //  public
  //  private
  //  protected
  // 不指定
  public Demo2() {}

  //  有参数构造器 与类同名无返回值
  public Demo2(String message) {
    System.out.println(message);
  }
}
