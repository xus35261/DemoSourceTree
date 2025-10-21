package com.itheima.demo1;

import java.util.Scanner;

/**
 * Operator 操作电影业务类
 *
 * @author xzx
 * @version 2025/09/13 12:51
 **/
public class Operator {

  private static int num;
  //  定义一个变量来存储所有的电影数据
  private Movie[] movies;

  //  展示所有的电影数据
  public void showAllMovies() {
    for (int i = 0; i < movies.length; i++) {
      System.out.println(movies[i].getMovieName() + "-" + movies[i].getScore());
    }
  }

  //  查询电影方法
  public void searchMovieById() {

    Scanner scanner = new Scanner(System.in);

    while (true){
      System.out.println("请输入电影id:");
      int id = scanner.nextInt();
          for (int i = 0; i < movies.length; i++) {
            if (movies[i].getId() == id) {
//              System.out.println(
//                  "找到了" + "-" + movies[i].getMovieName() + "-" + movies[i].getScore());
              System.out.println(
                  "找到了" + "-" + movies[i].toString());
              return;
            }
          }
      System.out.println("没有该电影");
    }

  }

  public Operator(Movie[] movies) {
    this.movies = movies;
  }

}