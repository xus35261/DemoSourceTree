import java.net.InetAddress;
import java.net.UnknownHostException;

/**
 * Demo6
 *
 * @author xzx
 * @version 2025/10/18 00:02
 */
public class Demo6 {
  public static void main(String[] args) throws UnknownHostException {
    InetAddress localHost = InetAddress.getLocalHost();
    System.out.println(localHost);
    String hostName = localHost.getHostName();
    System.out.println(hostName);
  }
}
