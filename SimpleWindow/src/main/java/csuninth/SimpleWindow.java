import javax.swing.*;
import java.awt.*;

public class SimpleWindow {
    public static void main(String[] args) {
        // 创建一个窗口对象
        JFrame frame = new JFrame("simple window");
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Hello World");
        panel.add(label);
        JButton button = new JButton("Click Me");
        panel.add(button);
        frame.add(panel);

        // 设置窗口大小：宽 400，高 300
        frame.setSize(400, 300);

        // 设置关闭窗口时，结束程序
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // 设置窗口居中
        frame.setLocationRelativeTo(null);

        // 显示窗口
        frame.setVisible(true);
    }
}