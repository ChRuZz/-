import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AutoClicker extends JFrame {
    private JTextField intervalField;
    private JTextField timesField;
    private JCheckBox leftClickCheck;
    private JCheckBox rightClickCheck;
    private JButton startButton;
    private JButton stopButton;
    private JLabel statusLabel;
    
    private Robot robot;
    private boolean isRunning = false;
    private Thread clickThread;
    
    public AutoClicker() {
        setTitle("连点器");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        try {
            robot = new Robot();
        } catch (AWTException e) {
            JOptionPane.showMessageDialog(this, "无法创建Robot对象", "错误", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
        
        initComponents();
    }
    
    private void initComponents() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel intervalPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        intervalPanel.add(new JLabel("点击间隔 (毫秒):"));
        intervalField = new JTextField("100", 10);
        intervalPanel.add(intervalField);
        
        JPanel timesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        timesPanel.add(new JLabel("点击次数 (0=无限):"));
        timesField = new JTextField("0", 10);
        timesPanel.add(timesField);
        
        JPanel clickTypePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        clickTypePanel.add(new JLabel("点击类型:"));
        leftClickCheck = new JCheckBox("左键", true);
        rightClickCheck = new JCheckBox("右键", false);
        clickTypePanel.add(leftClickCheck);
        clickTypePanel.add(rightClickCheck);
        
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        startButton = new JButton("开始");
        stopButton = new JButton("停止");
        stopButton.setEnabled(false);
        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        
        statusLabel = new JLabel("状态: 未运行");
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        mainPanel.add(intervalPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(timesPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(clickTypePanel);
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(buttonPanel);
        mainPanel.add(Box.createVerticalStrut(10));
        mainPanel.add(statusLabel);
        
        add(mainPanel);
        
        startButton.addActionListener(e -> startClicking());
        stopButton.addActionListener(e -> stopClicking());
        
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                stopClicking();
            }
        });
    }
    
    private void startClicking() {
        int interval;
        int times;
        
        try {
            interval = Integer.parseInt(intervalField.getText());
            times = Integer.parseInt(timesField.getText());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "请输入有效的数字", "输入错误", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (interval <= 0) {
            JOptionPane.showMessageDialog(this, "间隔必须大于0", "输入错误", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!leftClickCheck.isSelected() && !rightClickCheck.isSelected()) {
            JOptionPane.showMessageDialog(this, "请至少选择一种点击类型", "输入错误", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        isRunning = true;
        startButton.setEnabled(false);
        stopButton.setEnabled(true);
        intervalField.setEnabled(false);
        timesField.setEnabled(false);
        
        statusLabel.setText("状态: 运行中 (3秒后开始...)");
        
        clickThread = new Thread(() -> {
            try {
                Thread.sleep(3000);
                
                int clickCount = 0;
                while (isRunning) {
                    if (times > 0 && clickCount >= times) {
                        break;
                    }
                    
                    if (leftClickCheck.isSelected()) {
                        robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
                        robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
                    }
                    
                    if (rightClickCheck.isSelected()) {
                        robot.mousePress(InputEvent.BUTTON3_DOWN_MASK);
                        robot.mouseRelease(InputEvent.BUTTON3_DOWN_MASK);
                    }
                    
                    clickCount++;
                    
                    if (times > 0) {
                        final int count = clickCount;
                        SwingUtilities.invokeLater(() -> statusLabel.setText("状态: 运行中 (已点击 " + count + " 次)"));
                    }
                    
                    Thread.sleep(interval);
                }
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            } finally {
                SwingUtilities.invokeLater(() -> {
                    isRunning = false;
                    startButton.setEnabled(true);
                    stopButton.setEnabled(false);
                    intervalField.setEnabled(true);
                    timesField.setEnabled(true);
                    statusLabel.setText("状态: 已停止");
                });
            }
        });
        
        clickThread.start();
    }
    
    private void stopClicking() {
        isRunning = false;
        if (clickThread != null) {
            clickThread.interrupt();
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AutoClicker frame = new AutoClicker();
            frame.setVisible(true);
        });
    }
}
