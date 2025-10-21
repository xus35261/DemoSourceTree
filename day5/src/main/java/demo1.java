import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;

/**
 * demo1
 *
 * @author xzx
 * @version 2025/10/14 23:23
 */
public class demo1 {
  public static void main(String[] args) {
    Callable<Integer> callable = new Test3(10);
    FutureTask futureTask = new FutureTask<>(callable);
    Thread thread = new Thread(futureTask);
    thread.start();
    try {
      Object o = futureTask.get();
      String str = o.toString();
      System.out.println(str + "拿到的结果");
    } catch (InterruptedException | ExecutionException e) {
      throw new RuntimeException(e);
    }
  }
}

// 创建线程

class Test3 implements Callable<Integer> {

  private int n;

  public Test3(int n) {
    this.n = n;
  }

  @Override
  public Integer call() throws Exception {
    //    计算 1 - 1000000的和
    int num = 0;
    for (int i = 0; i < this.n; i++) {
      num += i;
    }

    return num;
  }
}
