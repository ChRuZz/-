package app;

import transport.TransportLayer;

public class Main {

    public static void main(String[] args) {

        // 创建客户端
        TransportLayer client =
                new TransportLayer("客户端");

        // 创建服务端
        TransportLayer server =
                new TransportLayer("服务端");

        // 建立连接
        client.activeOpen(server);

        System.out.println();

        // 发送数据
        client.send("hello", server);

        System.out.println();

        // 关闭连接
        client.close(server);
    }
}