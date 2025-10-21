import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * Demo4
 *
 * @author xzx
 * @version 2025/10/17 00:39
 */
public class Demo4 {
  public static void main(String[] args) {

    //    第一种方式创建线程池
    ThreadPoolExecutor pool =
        new ThreadPoolExecutor(
            3, // 核心
            5, // 最大
            2, // 存活时间
            TimeUnit.SECONDS, // 存活时间单位
            new LinkedBlockingDeque<>(5), // 线程存储方式
            Executors.defaultThreadFactory(), // 工厂
            new ThreadPoolExecutor.AbortPolicy()); // 工厂拒绝策略

    Runnable d2 = new D2();
    pool.execute(d2);
    pool.execute(d2);
    pool.execute(d2);
    pool.execute(d2);
    pool.execute(d2);
    pool.execute(d2);
  }
}

class D2 implements Runnable {

  @Override
  public void run() {
    for (int i = 0; i < 10; i++) {
      System.out.println("子线程2执行" + Thread.currentThread().getName() + +i);
    }
  }
}
