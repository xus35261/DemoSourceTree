package com.itheima;

/**
 * Demo3 创建实体类 成员变量必须私有，必须有getter和setter，必须指定构造器 用来存储数据
 *
 * @author xzx
 * @version 2025/09/30 11:15
 */
public class Demo3 {
  private String username;
  private int age;
  private String address;

  public Demo3() {}

  public Demo3(String username, int age, String address) {
    this.username = username;
    this.age = age;
    this.address = address;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    this.age = age;
  }

  public String getAddress() {
    return address;
  }

  public void setAddress(String address) {
    this.address = address;
  }
}
