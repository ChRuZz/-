package chat;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 8888);

        BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
        );

        PrintWriter out = new PrintWriter(
                socket.getOutputStream(),
                true
        );

        Scanner scanner = new Scanner(System.in);

        //输入用户名
        System.out.print("请输入用户名：");
        String username = scanner.nextLine();

        //先发用户名给服务器
        out.println(username);

        //接收线程
        new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null) {
                    System.out.println(msg);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }).start();

        //发送消息
        while (true) {
            String msg = scanner.nextLine();

            out.println(msg);
        }
    }
}