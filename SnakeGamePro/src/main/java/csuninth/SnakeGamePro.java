package csuninth;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

// 整个游戏的状态 Data
class GameData {
    static final int MAX_LENGTH = 256;
    static final int CELL_SIZE = 20;
    static final int FRUIT_COUNT = 5; // 食物数量改为5个

    int panelWidth;
    int panelHeight;

    // 游戏状态
    int framesCounter = 0;
    boolean gameOver = false;
    boolean pause = false;

    // 蛇：用数组存每一节方块的格子坐标
    int[] snakeX = new int[MAX_LENGTH];
    int[] snakeY = new int[MAX_LENGTH];
    int snakeLength = 1;

    // 当前移动方向（单位：格子）
    int dirX = 1;   // 1,0,-1,0
    int dirY = 0;

    // 是否允许再次转向（防止一格内连续转两次）
    boolean allowTurn = true;

    // 食物：改为数组存储多个食物
    int[] fruitX = new int[FRUIT_COUNT];
    int[] fruitY = new int[FRUIT_COUNT];
    boolean[] fruitActive = new boolean[FRUIT_COUNT];

    // 用来控制 "是否需要调用 change_data()"
    boolean act = false;
}

// 游戏主面板：负责主循环、输入、绘制
class GamePanel extends JPanel implements KeyListener, Runnable {

    private final GameData data = new GameData();
    private final Random random = new Random();

    // 输入状态
    private boolean upPressed = false;
    private boolean downPressed = false;
    private boolean leftPressed = false;
    private boolean rightPressed = false;

    // "一次性请求"，防止按住 P/Enter 连续触发
    private boolean pauseRequested = false;
    private boolean restartRequested = false;

    public GamePanel(int width, int height) {
        data.panelWidth = width;
        data.panelHeight = height;

        setPreferredSize(new Dimension(width, height));
        setBackground(Color.WHITE);

        setFocusable(true);
        addKeyListener(this);

        initGameData();

        Thread gameThread = new Thread(this);
        gameThread.start();
    }

    // 初始化游戏状态（相当于 raylib 里的 InitGame）
    private void initGameData() {
        data.framesCounter = 0;
        data.gameOver = false;
        data.pause = false;

        data.snakeLength = 1;
        data.dirX = 1;
        data.dirY = 0;
        data.allowTurn = true;

        // 初始化所有食物为不活跃状态
        for (int i = 0; i < GameData.FRUIT_COUNT; i++) {
            data.fruitActive[i] = false;
        }

        int startX = (data.panelWidth / (2 * GameData.CELL_SIZE)) * GameData.CELL_SIZE;
        int startY = (data.panelHeight / (2 * GameData.CELL_SIZE)) * GameData.CELL_SIZE;

        for (int i = 0; i < GameData.MAX_LENGTH; i++) {
            data.snakeX[i] = startX;
            data.snakeY[i] = startY;
        }
    }

    @Override
    public void run() {
        while (true) {
            erase_picture();

            if (data.act) {
                change_data();
            }

            game_forward_one_step();

            draw_picture(data);

            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    // 擦除画面：在 Swing 中实际由 paintComponent 完成，这里只是占位
    private void erase_picture() {
        // 不做事，真正清屏在 paintComponent 的 super.paintComponent(g) 里
    }

    /**
     * change_data：
     * - 只处理"输入导致的状态变化"
     *   * 改变方向（不允许直接 180 度掉头）
     *   * 切换暂停
     *   * 重新开始
     * - 不直接改蛇的位置
     */
    private void change_data() {
        // 先把这个"请求"消耗掉
        data.act = false;

        // GameOver 状态下，只关心是否请求重开
        if (data.gameOver) {
            if (restartRequested) {
                initGameData();
            }
            // 请求用完就清除
            restartRequested = false;
            pauseRequested = false;
            return;
        }

        // 非 GameOver 状态，可以处理暂停和方向
        if (pauseRequested) {
            data.pause = !data.pause;
            pauseRequested = false;
        }

        // 暂停时不改变方向
        if (data.pause) {
            return;
        }

        // 只有 allowTurn 为 true 时，才允许改变方向
        if (data.allowTurn) {
            // 不能和当前方向相反
            if (upPressed && data.dirY == 0) {
                data.dirX = 0;
                data.dirY = -1;
                data.allowTurn = false;
            } else if (downPressed && data.dirY == 0) {
                data.dirX = 0;
                data.dirY = 1;
                data.allowTurn = false;
            } else if (leftPressed && data.dirX == 0) {
                data.dirX = -1;
                data.dirY = 0;
                data.allowTurn = false;
            } else if (rightPressed && data.dirX == 0) {
                data.dirX = 1;
                data.dirY = 0;
                data.allowTurn = false;
            }
        }

        // 用完的一次性请求要清掉
        restartRequested = false;
    }

    /**
     * game_forward_one_step：
     * - 不管 act，每一帧都会被调用
     * - 真正推进游戏逻辑：
     *   * 移动蛇（控制移动速度）
     *   * 碰撞检测（墙、自身）
     *   * 生成 & 吃食物
     */
    private void game_forward_one_step() {
        if (data.gameOver || data.pause) {
            return;
        }

        data.framesCounter++;

        // 控制移动速度：每 N 帧移动一格
        int moveDelay = 5;
        if (data.framesCounter % moveDelay != 0) {
            return;
        }

        // 每移动一次就允许改变一次方向
        data.allowTurn = true;

        // 1. 让身体跟随
        for (int i = data.snakeLength - 1; i > 0; i--) {
            data.snakeX[i] = data.snakeX[i - 1];
            data.snakeY[i] = data.snakeY[i - 1];
        }

        // 2. 移动蛇头
        data.snakeX[0] += data.dirX * GameData.CELL_SIZE;
        data.snakeY[0] += data.dirY * GameData.CELL_SIZE;

        // 3. 撞墙检测
        if (data.snakeX[0] < 0 ||
                data.snakeY[0] < 0 ||
                data.snakeX[0] >= data.panelWidth ||
                data.snakeY[0] >= data.panelHeight) {
            data.gameOver = true;
            return;
        }

        // 4. 撞自己
        for (int i = 1; i < data.snakeLength; i++) {
            if (data.snakeX[0] == data.snakeX[i] &&
                    data.snakeY[0] == data.snakeY[i]) {
                data.gameOver = true;
                return;
            }
        }

        // 5. 检查并生成食物
        checkAndSpawnFruits();

        // 6. 吃食物检测：检查蛇头是否碰到任何一个活跃的食物
        for (int i = 0; i < GameData.FRUIT_COUNT; i++) {
            if (data.fruitActive[i] &&
                    data.snakeX[0] == data.fruitX[i] &&
                    data.snakeY[0] == data.fruitY[i]) {

                // 吃到食物，蛇身变长
                if (data.snakeLength < GameData.MAX_LENGTH) {
                    // 新身体节的初始位置先放在最后一节上
                    data.snakeX[data.snakeLength] = data.snakeX[data.snakeLength - 1];
                    data.snakeY[data.snakeLength] = data.snakeY[data.snakeLength - 1];
                    data.snakeLength++;
                }
                // 这个食物被吃掉，设为不活跃
                data.fruitActive[i] = false;
                break; // 一次只吃一个食物
            }
        }
    }

    // 检查并生成食物：确保场上有足够数量的食物
    private void checkAndSpawnFruits() {
        // 统计当前活跃的食物数量
        int activeFruits = 0;
        for (int i = 0; i < GameData.FRUIT_COUNT; i++) {
            if (data.fruitActive[i]) {
                activeFruits++;
            }
        }

        // 如果活跃食物数量不足，就生成新的食物
        while (activeFruits < GameData.FRUIT_COUNT) {
            for (int i = 0; i < GameData.FRUIT_COUNT; i++) {
                if (!data.fruitActive[i]) {
                    if (spawnFruit(i)) {
                        activeFruits++;
                        break; // 一次只生成一个食物
                    }
                }
            }
        }
    }

    // 在随机位置生成一个食物
    private boolean spawnFruit(int fruitIndex) {
        int cols = data.panelWidth / GameData.CELL_SIZE;
        int rows = data.panelHeight / GameData.CELL_SIZE;

        int attempts = 0;
        final int MAX_ATTEMPTS = 100; // 防止无限循环

        while (attempts < MAX_ATTEMPTS) {
            int fx = random.nextInt(cols) * GameData.CELL_SIZE;
            int fy = random.nextInt(rows) * GameData.CELL_SIZE;

            boolean conflict = false;

            // 检查是否与蛇身冲突
            for (int i = 0; i < data.snakeLength; i++) {
                if (data.snakeX[i] == fx && data.snakeY[i] == fy) {
                    conflict = true;
                    break;
                }
            }

            // 检查是否与其他食物冲突
            if (!conflict) {
                for (int i = 0; i < GameData.FRUIT_COUNT; i++) {
                    if (data.fruitActive[i] && data.fruitX[i] == fx && data.fruitY[i] == fy) {
                        conflict = true;
                        break;
                    }
                }
            }

            if (!conflict) {
                data.fruitX[fruitIndex] = fx;
                data.fruitY[fruitIndex] = fy;
                data.fruitActive[fruitIndex] = true;
                return true;
            }

            attempts++;
        }
        return false; // 生成失败
    }

    // draw_picture：这里只是根据 data 调用 repaint，真正画在 paintComponent 里
    private void draw_picture(GameData data) {
        repaint();
    }

    // Swing 的真正绘制函数
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // 画网格
        g.setColor(new Color(230, 230, 230));
        for (int x = 0; x <= data.panelWidth; x += GameData.CELL_SIZE) {
            g.drawLine(x, 0, x, data.panelHeight);
        }
        for (int y = 0; y <= data.panelHeight; y += GameData.CELL_SIZE) {
            g.drawLine(0, y, data.panelWidth, y);
        }

        // 画蛇
        for (int i = 0; i < data.snakeLength; i++) {
            if (i == 0) {
                g.setColor(new Color(0, 0, 150));     // 蛇头
            } else {
                g.setColor(new Color(0, 0, 255));
            }
            g.fillRect(data.snakeX[i], data.snakeY[i], GameData.CELL_SIZE, GameData.CELL_SIZE);
        }

        // 画食物：绘制所有活跃的食物
        for (int i = 0; i < GameData.FRUIT_COUNT; i++) {
            if (data.fruitActive[i]) {
                // 使用不同的颜色区分不同的食物
                Color[] fruitColors = {
                        new Color(135, 206, 235), // 天空蓝
                        new Color(255, 182, 193), // 浅粉红
                        new Color(152, 251, 152), // 浅绿色
                        new Color(255, 215, 0),   // 金色
                        new Color(186, 85, 211)   // 中紫色
                };
                g.setColor(fruitColors[i % fruitColors.length]);
                g.fillRect(data.fruitX[i], data.fruitY[i], GameData.CELL_SIZE, GameData.CELL_SIZE);
            }
        }

        // 状态文字
        g.setColor(Color.DARK_GRAY);
        g.drawString("方向键移动，P 暂停，Enter 重新开始", 10, 20);

        if (data.pause && !data.gameOver) {
            g.setFont(g.getFont().deriveFont(24f));
            drawCenteredString(g, "GAME PAUSED", getWidth(), getHeight());
        }

        if (data.gameOver) {
            g.setFont(g.getFont().deriveFont(24f));
            drawCenteredString(g, "GAME OVER - Press Enter to restart", getWidth(), getHeight());
        }
    }

    // 画居中文本的小工具
    private void drawCenteredString(Graphics g, String text, int width, int height) {
        FontMetrics fm = g.getFontMetrics();
        int x = (width - fm.stringWidth(text)) / 2;
        int y = (height - fm.getHeight()) / 2 + fm.getAscent();
        g.drawString(text, x, y);
    }

    // ================= 键盘输入处理 =================

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        switch (code) {
            case KeyEvent.VK_UP -> upPressed = true;
            case KeyEvent.VK_DOWN -> downPressed = true;
            case KeyEvent.VK_LEFT -> leftPressed = true;
            case KeyEvent.VK_RIGHT -> rightPressed = true;
            case KeyEvent.VK_P -> pauseRequested = true;
            case KeyEvent.VK_ENTER -> restartRequested = true;
        }

        // 输入状态发生变化了，标记 act = true，让下一轮循环调用 change_data()
        data.act = true;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();

        switch (code) {
            case KeyEvent.VK_UP -> upPressed = false;
            case KeyEvent.VK_DOWN -> downPressed = false;
            case KeyEvent.VK_LEFT -> leftPressed = false;
            case KeyEvent.VK_RIGHT -> rightPressed = false;
        }
        // 松开键这里一般不需要 act，不过保留也没问题
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }
}

/**
 * @author 21566
 */ // 主窗口
public class SnakeGamePro extends JFrame {

    public SnakeGamePro() {
        setTitle("Swing 贪吃蛇（5个食物版本）");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GamePanel panel = new GamePanel(800, 450);
        add(panel);
        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        panel.requestFocusInWindow();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SnakeGamePro::new);
    }
}