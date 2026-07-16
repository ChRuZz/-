package csuninth;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

class Data {
    int x;
    int y;

    public Data(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

// 游戏的主面板
class GamePanel extends JPanel implements KeyListener, Runnable {

    private Data data;
    private JTextField text;

    // act：输入状态是否“脏”，需要重新计算方向 / 是否在动
    private boolean act = false;

    // 当前运动方向（每一帧移动多少像素）
    private int vx = 0;
    private int vy = 0;

    // 按键状态
    private boolean upPressed = false;
    private boolean downPressed = false;
    private boolean leftPressed = false;
    private boolean rightPressed = false;

    public GamePanel() {
        data = new Data(100, 100);

        setLayout(null);

        text = new JTextField("移动我: WASD");
        text.setBounds(data.x, data.y, 120, 30);
        add(text);

        setFocusable(true);
        addKeyListener(this);

        Thread gameThread = new Thread(this);
        gameThread.start();
    }

    // ===================== 对应伪代码 =====================
    // Data data = new Data();
    //
    // while (true) {
    //     erase_picture();
    //
    //     if (act) {
    //         change_data();
    //     }
    //
    //     game_forward_one_step();
    //
    //     draw_picture(data);
    // }
    // =====================================================

    @Override
    public void run() {
        while (true) {
            erase_picture();

            if (act) {
                change_data();  // 只在输入状态变化时才重算 vx / vy
            }

            game_forward_one_step(); // 每一帧都用当前 vx / vy 推进一步
            draw_picture(data);

            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void erase_picture() {
        // 清屏逻辑交给 paintComponent 里的 super.paintComponent(g)
    }

    /**
     * change_data():
     *   - 根据当前按键状态，计算 vx, vy
     *   - 同时决定“是否在运动”（实际上就是看 vx, vy 是否为 0）
     *   - 处理完后把 act 清零（本帧不再重复算）
     */
    private void change_data() {
        int speed = 4;

        vx = 0;
        vy = 0;

        if (upPressed)    vy -= speed;
        if (downPressed)  vy += speed;
        if (leftPressed)  vx -= speed;
        if (rightPressed) vx += speed;

        // 根据 vx / vy 判断是否在运动
        boolean moving = !(vx == 0 && vy == 0);

        // 这里你可以根据需要再留一个“是否在运动”的标志位，
        // 目前直接用 moving 变量就够用了

        // 本次输入变化已经处理完了，清除脏标记
        act = false;
    }

    /**
     * game_forward_one_step():
     *   - 每一帧都调用，用当前的 vx / vy 推进位置
     *   - 再做边界限制
     */
    private void game_forward_one_step() {
        data.x += vx;
        data.y += vy;

        // 边界限制
        if (data.x < 0) data.x = 0;
        if (data.y < 0) data.y = 0;

        if (data.x > getWidth() - text.getWidth()) {
            data.x = getWidth() - text.getWidth();
        }
        if (data.y > getHeight() - text.getHeight()) {
            data.y = getHeight() - text.getHeight();
        }
    }

    private void draw_picture(Data data) {
        text.setLocation(data.x, data.y);
        repaint();
    }
    // ================= 键盘处理 =================

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_W) {
            upPressed = true;
        } else if (code == KeyEvent.VK_S) {
            downPressed = true;
        } else if (code == KeyEvent.VK_A) {
            leftPressed = true;
        } else if (code == KeyEvent.VK_D) {
            rightPressed = true;
        }

        // 输入状态改变了，打上“脏标记”
        act = true;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_W) {
            upPressed = false;
        } else if (code == KeyEvent.VK_S) {
            downPressed = false;
        } else if (code == KeyEvent.VK_A) {
            leftPressed = false;
        } else if (code == KeyEvent.VK_D) {
            rightPressed = false;
        }

        // 输入状态改变了，打上“脏标记”，下一帧重新算 vx / vy
        act = true;
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}

// 主窗口
class MoveTextFieldGame extends JFrame {

    public MoveTextFieldGame() {
        setTitle("简单 Swing 游戏：移动文本框 (WASD)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        GamePanel panel = new GamePanel();
        add(panel);

        setVisible(true);

        panel.requestFocusInWindow();
    }

    public static void main(String[] args) {
        new MoveTextFieldGame();
    }
}