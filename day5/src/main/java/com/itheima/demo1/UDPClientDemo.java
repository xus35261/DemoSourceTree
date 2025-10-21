package com.itheima.demo1;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

/**
 * UDPClientDemo UDP客户端类
 *
 * @author xzx
 * @version 2025/10/18 23:49
 */
public class UDPClientDemo {
  public static void main(String[] args) throws Exception {

    // 创建客户端对象
    DatagramSocket socket = new DatagramSocket();
    Scanner sc = new Scanner(System.in);
    while (true) {
      System.out.println("请输入要发送的消息：");
      String msg = sc.nextLine();

      // 创建数据包对象
      byte[] b = msg.getBytes();
      DatagramPacket packet = new DatagramPacket(b, b.length, InetAddress.getLocalHost(), 8000);
      // 发送数据
      socket.send(packet);
      if (msg.equals("exit")) {
        socket.close();
        break;
      }
      // 释放资源
      //      socket.close();
    }
  }
}
