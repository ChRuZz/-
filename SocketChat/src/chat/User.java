package chat;

import java.io.PrintWriter;

public class User {
    String name;
    PrintWriter out;
    String group = "default";

    public User(String name, PrintWriter out) {
        this.name = name;
        this.out = out;
    }
}
