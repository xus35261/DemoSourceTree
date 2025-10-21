import java.util.Objects;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Movie bean
 *
 * @author xzx
 * @version 2025/10/05 17:47
 */

// 自动生成get set 无参 有参构造器

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Movie {
  private String movieName; // 电影名称
  private String author; // 主演
  private double score; // 评分
  private int hot; // 热度

  @Override
  public boolean equals(Object o) {
    if (o == null || getClass() != o.getClass()) return false;
    Movie movie = (Movie) o;
    return Double.compare(score, movie.score) == 0
        && hot == movie.hot
        && Objects.equals(movieName, movie.movieName)
        && Objects.equals(author, movie.author);
  }

  @Override
  public int hashCode() {
    return Objects.hash(movieName, author, score, hot);
  }
}
