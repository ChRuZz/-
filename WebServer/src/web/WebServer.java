package web;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class WebServer {

    public static void main(String[] args) throws Exception {

        int port = 8080;

        ServerSocket serverSocket =
                new ServerSocket(port);

        System.out.println("WebServer启动成功，端口: " + port);

        while (true) {

            Socket client = serverSocket.accept();

            System.out.println("\n=== 新连接 ===");

            BufferedReader in =
                    new BufferedReader(
                            new InputStreamReader(client.getInputStream())
                    );

            String line;

            // 第一行请求
            String requestLine = in.readLine();

            // 防止空请求
            if (requestLine == null) {

                client.close();

                continue;
            }

            System.out.println(requestLine);

            String[] parts =
                    requestLine.split(" ");

            String fileName =
                    parts[1];

            System.out.println("请求文件: " + fileName);

            // 继续读取剩余请求头
            while ((line = in.readLine()) != null) {

                if (line.isEmpty()) {
                    break;
                }
            }

            System.out.println("===== 请求结束 =====");

            PrintWriter out =
                    new PrintWriter(client.getOutputStream());

            // 默认首页
            if (fileName.equals("/")) {
                fileName = "/index.html";
            }

            // 去掉前面的
            fileName = fileName.substring(1);

            File file = new File(fileName);

            if (file.exists()) {

                BufferedReader fileReader =
                        new BufferedReader(
                                new FileReader(file)
                        );

                out.println("HTTP/1.1 200 OK");
                out.println("Content-Type: text/html");
                out.println();

                String fileLine;

                while ((fileLine = fileReader.readLine()) != null) {

                    out.println(fileLine);
                }

                fileReader.close();

            } else {

                out.println("HTTP/1.1 404 Not Found");
                out.println("Content-Type: text/html");
                out.println();

                out.println("""
<html>
<body>
<h1>404 Not Found</h1>
</body>
</html>
""");
            }

            out.flush();

            client.close();
        }
    }
}