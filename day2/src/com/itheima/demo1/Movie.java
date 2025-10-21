package com.itheima.demo1;

/**
 * Movie 电影类
 *
 * @author xzx
 * @version 2025/09/13 12:51
 **/
public class Movie {

  /**
   * 定义JavaBean 必须有get set 公共的无参构造器 成员变量必须私有
   */
  //  唯一id
  private int id;
  //  电影名称
  private String movieName;
  //  电影评分
  private double score;
  //  导演名称
  private String userName;

  public int getId() {
    return id;
  }


  public void setId(int id) {
    this.id = id;
  }

  public String getMovieName() {
    return movieName;
  }

  public void setMovieName(String movieName) {
    this.movieName = movieName;
  }

  public double getScore() {
    return score;
  }

  public void setScore(int score) {
    this.score = score;
  }

  public String getUserName() {
    return userName;
  }

  public void setUserName(String userName) {
    this.userName = userName;
  }

  public Movie() {
  }

  public Movie(String userName, double score, String movieName, int id) {
    this.userName = userName;
    this.score = score;
    this.movieName = movieName;
    this.id = id;
  }

  @Override
  public String toString() {
    return "Movie{" +
        "id=" + id +
        ", movieName='" + movieName + '\'' +
        ", score=" + score +
        ", userName='" + userName + '\'' +
        '}';
  }
}