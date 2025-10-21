import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.function.Consumer;

/**
 * MovieService
 *
 * @author xzx
 * @version 2025/10/05 19:28
 */
public class MovieService {

  private static final List<Movie> movieList = new ArrayList<>();
  private static final Scanner sc = new Scanner(System.in);

  //  开始
  public void start() {
    while (true) {
      System.out.println("电影操作系统");
      System.out.println("1. 上架电影");
      System.out.println("2. 下架某个电影");
      System.out.println("3. 查询某个电影");
      System.out.println("4. 下架某个主演参演的全部电影");
      System.out.println("5. 查询所有电影");
      System.out.println("6. 退出");
      System.out.println("请输入操作命令");
      String num = sc.next();

      switch (num) {
        case "1":
          addMovie();
          break;
        case "2":
          delMovie();
          break;
        case "3":
          queryMovie();
          break;
        case "4":
          delMovieByAuthor();
          break;
        case "5":
          queryAllMovie();
          break;
        case "6":
          System.out.println("退出成功");
          return;
        default:
          System.out.println("没有对应的命令");
          break;
      }
    }
  }

  //  查询所有电影
  private void queryAllMovie() {
    if (!movieList.isEmpty()) {
      movieList.forEach(
          new Consumer<Movie>() {
            @Override
            public void accept(Movie movie) {
              System.out.println(movie.toString());
            }
          });
    } else {
      System.out.println("暂无更多电影------");
    }
  }

  //  下架某个主演参演的电影
  private void delMovieByAuthor() {
    if (movieList.isEmpty()) {
      System.out.println("当前没有电影，请先上架电影");
      return;
    }
    System.out.println("请输入包含的主演的名称");
    String au = sc.next();
    for (int i = 0; i < movieList.size(); i++) {
      if (movieList.get(i).getAuthor().contains(au)) {
        movieList.remove(i);
        i--;
      }
    }
  }

  //  查询某个电影
  private void queryMovie() {
    System.out.println("请输入电影名称");
    String mv = sc.next();
    movieList.forEach(
        new Consumer<Movie>() {
          @Override
          public void accept(Movie movie) {
            if (movie.getMovieName().equals(mv)) {
              System.out.println(movie);
            }
          }
        });
  }

  //  下架电影
  private void delMovie() {
    if (movieList.isEmpty()) {
      System.out.println("当前没有电影，请先上架电影");
      return;
    }
    System.out.println("请输入要下架的电影名称");
    String mv = sc.next();

    for (int i = 0; i < movieList.size(); i++) {
      if (movieList.get(i).getMovieName().equals(mv)) {
        movieList.remove(movieList.get(i));
        i--;
      }
    }
    System.out.println("封杀成功");
    // 展示全部电影
  }

  //  上架电影
  private void addMovie() {
    System.out.println("请输入电影名称:");
    String movieName = sc.next();
    System.out.println("请输入主演:");
    String author = sc.next();
    System.out.println("请输入评分:");
    double score = sc.nextDouble();
    System.out.println("请输入热度:");
    int hot = sc.nextInt();

    Movie movie = new Movie(movieName, author, score, hot);
    boolean add = movieList.add(movie);
    System.out.println("上架成功---------");
  }
}
