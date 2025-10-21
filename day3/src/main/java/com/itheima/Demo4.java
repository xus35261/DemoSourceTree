package com.itheima;

/**
 * Demo4
 *
 * @author xzx
 * @version 2025/09/30 11:21
 */
public class Demo4 {
  // 静态变量，跟随类初始化,只初始化一次，所有对象共享
  public static int num;

  //  实力变量，每次创建对象都加载，实例名.变量
  public String userName;

  //  可以省略，访问其他类时必须带类名
  public static void main(String[] args) {
    num++;
    Demo4.num++;

    People people = new People();
    People.load();
    int sum = Utils.sum(10, 20);
    System.out.println(sum);
  }

  //  静态方法，未创建对象的时候调用，不能直接访问实例变量和实例方法，类名.静态方法名()
  //  实例方法， 对象名.方法名() 可以访问实例成员和静态成员
  //  设计工具类
  //  单继承，多层继承 祖宗类 Object 余胜军
  //  就近原则

}
