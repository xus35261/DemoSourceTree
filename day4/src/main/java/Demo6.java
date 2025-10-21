import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.io.Writer;

/**
 * Demo6
 *
 * @author xzx
 * @version 2025/10/09 22:30
 */
public class Demo6 {
  public static void main(String[] args) {
    try (Reader reader =
            new FileReader(
                "/Users/xzx/Desktop/MyAssets/DemoProject/2025/09/demo5/day4/src/main/java/b.txt");
        Writer writer =
            new FileWriter(
                "/Users/xzx/Desktop/MyAssets/DemoProject/2025/09/demo5/day4/src/main/java/b.txt")) {
      char read = (char) reader.read();
      System.out.println(read);
      writer.write("山东省烟台市海阳市");
    } catch (Exception e) {
      throw new RuntimeException(e);
    }
  }
}
