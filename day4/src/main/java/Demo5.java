import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/**
 * Demo5
 *
 * @author xzx
 * @version 2025/10/07 13:22
 */
public class Demo5 {
  public static void main(String[] args) throws Exception {
    InputStream fis = new FileInputStream(new File("day4/src/main/java/b.txt"));
    int read = fis.read();
    System.out.println(read);
    int b;
    while ((b = fis.read()) != -1) {
      System.out.print((char) b);
    }

    OutputStream fos = new FileOutputStream("day4/src/main/java/c.txt", true);
    fos.write("山东省".getBytes());
    fis.close();
    fos.close();
  }
}
