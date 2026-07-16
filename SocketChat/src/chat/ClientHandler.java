package chat;

import java.io.*;
import java.net.Socket;
import java.util.ArrayList;

public class ClientHandler extends Thread {

    private Socket socket;

    //存用户
    public static ArrayList<User> users = new ArrayList<>();

    private String username;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    //查用户
    private User findUser(String name) {
        synchronized (users) {
            for (User u : users) {
                if (u.name.equals(name)) {
                    return u;
                }
            }
        }
        return null;
    }

    //私聊
    private void privateMsg(String target, String msg) {
        User u = findUser(target);
        if (u != null) {
            u.out.println("[私聊] " + username + "： " + msg);
        }
    }

    //群组
    private void groupMsg(String group, String msg) {
        synchronized (users) {
            for (User u : users) {
                if (group.equals(u.group)) {
                    u.out.println("[群聊-" + group + "] " + username + "： " + msg);
                }
            }
        }
    }

    @Override
    public void run() {

        try {

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(),
                    true
            );

            //第一条消息是用户名
            username = in.readLine();

            User user = new User(username, out);

            synchronized (users) {
                users.add(user);
            }

            //广播上线信息 + 在线人数
            broadcast("系统：" + username + " 上线了（在线人数：" + users.size() + "）");

            String msg;

            while ((msg = in.readLine()) != null) {

                //加入群组
                if (msg.startsWith("/join")) {

                    String group = msg.split(" ")[1];
                    user.group = group;
                    user.out.println("系统：已加入群组 " + group);

                    continue;
                }

                //私聊
                if (msg.startsWith("@")) {
                    int idx = msg.indexOf(" ");
                    String target = msg.substring(1, idx);
                    String content = msg.substring(idx + 1);
                    privateMsg(target, content);
                    continue;
                }

                //群聊
                if (msg.startsWith("#")) {
                    int idx = msg.indexOf(" ");
                    String group = msg.substring(1, idx);
                    String content = msg.substring(idx + 1);
                    groupMsg(group, content);
                    continue;
                }

                //普通广播
                broadcast(username + "： " + msg);
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {

            //用户下线
            synchronized (users) {

                users.removeIf(u -> u.name.equals(username));

                broadcast("系统：" + username + " 下线了（在线人数：" + users.size() + "）");
            }
        }
    }

    //广播方法
    private void broadcast(String msg) {

        synchronized (users) {

            for (User u : users) {
                u.out.println(msg);
            }
        }
    }
}