import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Demo3
 *
 * @author xzx
 * @version 2025/10/06 23:04
 */
public class Demo3 {
  public static void main(String[] args) {
    ArrayList<Integer> arrs = new ArrayList<>();
    arrs.add(1);
    arrs.add(2);
    arrs.add(3);
    arrs.add(4);
    List<Integer> collect =
        arrs.stream()
            .filter(
                s -> {
                  System.out.println("过滤" + s);
                  return s > 1;
                })
            .collect(Collectors.toList());

    System.out.println(collect + "哈哈");

    arrs.stream().sorted().forEach(System.out::println);
    test("往里", 2, 3, 4, 5, 6);
  }

  public static void test(String name, int... num) {
    System.out.println(Arrays.toString(num));
  }
}
