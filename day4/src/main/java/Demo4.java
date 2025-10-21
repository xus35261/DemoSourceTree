import java.io.File;
import java.io.UnsupportedEncodingException;

/**
 * Demo4
 *
 * @author xzx
 * @version 2025/10/06 23:30
 */
public class Demo4 {
  public static void main(String[] args) throws UnsupportedEncodingException {

    File file = new File("/Users/xzx/Downloads/a.jpg");
    String name = file.getName();
    String path = file.getPath();
    boolean file1 = file.isFile();
    System.out.println(name);
    System.out.println(path);
    System.out.println(file1);

    File file2 = new File("demo5/day4/src/main/java/b.txt");
    long length = file2.length();
    String name1 = file2.getName();
    System.out.println(length);
    System.out.println(name1);
    File[] files = file2.listFiles();
    String[] list = file2.list();
    System.out.println(files);
    System.out.println(list);

    String n = "山东";
    byte[] bytes = n.getBytes("GBK");
    System.out.println(bytes);
    String s = new String(bytes, "GBK");
    System.out.println(s);
  }
}
