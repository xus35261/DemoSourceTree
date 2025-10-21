package com.itheima.demo2;

import java.io.DataInputStream;
import java.io.InputStream;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * TCPServerDemo TCP服务端通信
 *
 * @author xzx
 * @version 2025/10/19 23:11
 */
public class TCPServerDemo {
  public static void main(String[] args) throws Exception {
    System.out.println("服务端启动了");
    ServerSocket serverSocket = new ServerSocket(9999);
    Socket socket = serverSocket.accept();
    InputStream is = socket.getInputStream();
    DataInputStream dis = new DataInputStream(is);
    while (true) {
      String s = dis.readUTF();
      System.out.println("服务端接收到数据了:" + s);
      if ("exit".equals(s)) {
        System.out.println("服务端关闭了");
        socket.close();
        break;
      }
    }
  }
}
