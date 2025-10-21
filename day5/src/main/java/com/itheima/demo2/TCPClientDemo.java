package com.itheima.demo2;

import java.io.DataOutputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.util.Scanner;

/**
 * TCPClientDemo TCP客户端通信
 *
 * @author xzx
 * @version 2025/10/19 23:11
 */
public class TCPClientDemo {
  public static void main(String[] args) throws Exception {
    Socket socket = new Socket(InetAddress.getLocalHost(), 9999);
    OutputStream os = socket.getOutputStream();
    DataOutputStream dos = new DataOutputStream(os);
    Scanner scanner = new Scanner(System.in);
    while (true) {
      System.out.println("请输入消息：");
      String s = scanner.nextLine();
      dos.writeUTF(s);
      if ("exit".equals(s)) {
        System.out.println("客户端关闭了");
        socket.close();
        break;
      }
    }
    //    socket.close();
  }
}
