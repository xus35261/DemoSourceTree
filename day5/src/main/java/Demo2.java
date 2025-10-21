import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/**
 * Demo2
 *
 * @author xzx
 * @version 2025/10/16 23:43
 */
public class Demo2 {
  public static void main(String[] args) {
    //    T1 t1 = new T1();
    //    t1.start();
    //    Thread t2 = new Thread(new T2());
    //    t2.start();
    FutureTask futureTask = new FutureTask(new T3());
    Thread t3 = new Thread(futureTask);
    t3.start();
    try {
      Integer i = (Integer) futureTask.get();
      System.out.println(i);
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    } catch (ExecutionException e) {
      throw new RuntimeException(e);
    }
  }
}

// 创建线程第三种方法
class T3 implements Callable<Integer> {

  @Override
  public Integer call() throws Exception {
    int num = 0;
    for (int i = 0; i < 100000; i++) {
      num += i;
    }
    return num;
  }
}

// 创建线程第二种方法
class T2 implements Runnable {

  @Override
  public void run() {
    for (int i = 0; i < 1000; i++) {
      System.out.println("子线程2执行" + i);
    }
  }
}

// 创建线程第一种方法

class T1 extends Thread {

  @Override
  public void run() {
    for (int i = 0; i < 1000; i++) {
      System.out.println("子线程1执行" + i);
    }
  }
}
