import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Demo3
 *
 * @author xzx
 * @version 2025/10/17 00:29
 */
public class Demo3 {
  private final Lock lock = new ReentrantLock();

  public static void main(String[] args) {}

  public static void test1() {
    synchronized (Demo3.class) {
      System.out.println("测试");
    }
  }

  public void test3() {

    try {
      lock.lock();
      System.out.println("测试");
    } catch (Exception e) {
      throw new RuntimeException(e);
    } finally {
      lock.unlock();
    }
  }

  public synchronized void test2() {}

  public void test() {
    synchronized (this) {
      System.out.println("测试");
    }
  }
}
