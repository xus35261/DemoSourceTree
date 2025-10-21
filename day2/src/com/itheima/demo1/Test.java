package com.itheima.demo1;

/**
 * Test 主业务类
 *
 * @author xzx
 * @version 2025/09/13 12:51
 **/
public class Test {

  public static void main(String[] args) {
    //  定义一个电影数组，存储所有的数据
    Movie[] movies = new Movie[5];
    movies[0] = new Movie("唐小白", 7.9, "出拳吧，妈妈", 1);
    movies[1] = new Movie("许宏宇", 8.7, "一点就到家", 2);
    movies[2] = new Movie("罗兰·埃默里奇", 7.9, "月球陨落", 3);
    movies[3] = new Movie("思明", 2.9, "小美人鱼的奇幻冒险", 4);
    movies[4] = new Movie("徐克", 9.6, "长津湖之水门桥", 5);

    Operator operator = new Operator(movies);
//    展示出所有的数据
    operator.showAllMovies();

//    根据电影编号id查询出某个电影的详细数据
    operator.searchMovieById();
  }
}