package com.itheima.demo1;

import java.net.DatagramPacket;
import java.net.DatagramSocket;

/**
 * UDPServerDemo UDP服务端类
 *
 * @author xzx
 * @version 2025/10/18 23:49
 */
public class UDPServerDemo {
  public static void main(String[] args) throws Exception {
    // 创建服务端对象
    DatagramSocket socket = new DatagramSocket(8000);
    while (true) {

      // 创建接收的数据
      byte[] bytes = new byte[1024 * 64];
      DatagramPacket packet = new DatagramPacket(bytes, bytes.length);
      socket.receive(packet);
      if (new String(bytes, 0, packet.getLength()).equals("exit")) {
        socket.close();
        break;
      }
      System.out.println("服务端接收到的数据：" + new String(bytes, 0, packet.getLength()));

      // 释放资源
      //      socket.close();
    }
  }
}
