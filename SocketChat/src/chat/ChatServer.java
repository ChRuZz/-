package chat;

import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {

    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket = new ServerSocket(8888);

        System.out.println("服务器启动成功");

        while (true) {

            Socket socket = serverSocket.accept();

            new ClientHandler(socket).start();
        }
    }
}