import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.Random;

public class Game2048 extends JFrame {
    private static final int SIZE = 4;
    private int[][] board;
    private int score;
    private boolean gameOver;
    private final Random random = new Random();

    private final JLabel[][] tileLabels;
    private final JLabel scoreLabel;
    private final JLabel statusLabel;

    // 颜色配置
    private static final Color[] TILE_COLORS = {
            new Color(0xCDC1B4), // 0
            new Color(0xEEE4DA), // 2
            new Color(0xEDE0C8), // 4
            new Color(0xF2B179), // 8
            new Color(0xF59563), // 16
            new Color(0xF67C5F), // 32
            new Color(0xF65E3B), // 64
            new Color(0xEDCF72), // 128
            new Color(0xEDCC61), // 256
            new Color(0xEDC850), // 512
            new Color(0xEDC53F), // 1024
            new Color(0xEDC22E)  // 2048
    };

    private static final Color[] TEXT_COLORS = {
            new Color(0x776E65), // 浅色数字
            new Color(0xF9F6F2)  // 深色数字
    };

    public Game2048() {
        setTitle("2048 Game - JDK 22");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // 初始化游戏板
        board = new int[SIZE][SIZE];
        tileLabels = new JLabel[SIZE][SIZE];

        // 主面板
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.setBackground(new Color(0xFAF8EF));

        // 标题和分数面板
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0xFAF8EF));

        JLabel titleLabel = new JLabel("2048");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 48));
        titleLabel.setForeground(new Color(0x776E65));

        JPanel scorePanel = new JPanel();
        scorePanel.setBackground(new Color(0xBBADA0));
        scorePanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));

        JLabel scoreText = new JLabel("SCORE");
        scoreText.setFont(new Font("Arial", Font.BOLD, 14));
        scoreText.setForeground(new Color(0xEEE4DA));

        scoreLabel = new JLabel("0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scoreLabel.setForeground(Color.WHITE);

        scorePanel.setLayout(new BoxLayout(scorePanel, BoxLayout.Y_AXIS));
        scorePanel.add(scoreText);
        scorePanel.add(scoreLabel);

        headerPanel.add(titleLabel, BorderLayout.WEST);
        headerPanel.add(scorePanel, BorderLayout.EAST);

        // 状态标签
        statusLabel = new JLabel("使用方向键移动方块，R键重新开始");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        statusLabel.setForeground(new Color(0x776E65));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // 游戏板面板
        JPanel boardPanel = new JPanel(new GridLayout(SIZE, SIZE, 10, 10));
        boardPanel.setBackground(new Color(0xBBADA0));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        boardPanel.setPreferredSize(new Dimension(400, 400));

        // 初始化方块标签
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                tileLabels[row][col] = new JLabel("", SwingConstants.CENTER);
                tileLabels[row][col].setFont(new Font("Arial", Font.BOLD, 32));
                tileLabels[row][col].setOpaque(true);
                tileLabels[row][col].setPreferredSize(new Dimension(80, 80));
                boardPanel.add(tileLabels[row][col]);
            }
        }

        // 控制面板
        JPanel controlPanel = new JPanel();
        controlPanel.setBackground(new Color(0xFAF8EF));

        JButton newGameButton = new JButton("新游戏 (R)");
        newGameButton.setFont(new Font("Arial", Font.BOLD, 14));
        newGameButton.setFocusable(false);
        newGameButton.addActionListener(e -> resetGame());

        controlPanel.add(newGameButton);

        // 底部面板（状态 + 控制）
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new BorderLayout());
        bottomPanel.setBackground(new Color(0xFAF8EF));
        bottomPanel.add(statusLabel, BorderLayout.NORTH);
        bottomPanel.add(controlPanel, BorderLayout.SOUTH);

// 添加到主面板
        mainPanel.add(headerPanel, BorderLayout.NORTH);
        mainPanel.add(boardPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);

        // 键盘监听
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (gameOver && e.getKeyCode() != KeyEvent.VK_R) {
                    return;
                }

                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP:
                        moveUp();
                        break;
                    case KeyEvent.VK_DOWN:
                        moveDown();
                        break;
                    case KeyEvent.VK_LEFT:
                        moveLeft();
                        break;
                    case KeyEvent.VK_RIGHT:
                        moveRight();
                        break;
                    case KeyEvent.VK_R:
                        resetGame();
                        break;
                }
            }
        });

        // 初始化游戏
        resetGame();
        setFocusable(true);
    }

    private void resetGame() {
        // 清空游戏板
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                board[row][col] = 0;
            }
        }

        score = 0;
        gameOver = false;

        // 添加两个初始方块
        addRandomTile();
        addRandomTile();

        updateDisplay();
        statusLabel.setText("使用方向键移动方块，R键重新开始");
    }

    private void addRandomTile() {
        // 查找空位置
        int emptyCells = 0;
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 0) {
                    emptyCells++;
                }
            }
        }

        if (emptyCells == 0) {
            return;
        }

        // 随机选择一个空位置
        int target = random.nextInt(emptyCells);
        int value = random.nextInt(10) == 0 ? 4 : 2; // 10%的概率生成4

        // 放置方块
        int count = 0;
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 0) {
                    if (count == target) {
                        board[row][col] = value;
                        return;
                    }
                    count++;
                }
            }
        }
    }

    private void moveUp() {
        boolean moved = false;

        for (int col = 0; col < SIZE; col++) {
            // 合并相同数字
            for (int row = 0; row < SIZE - 1; row++) {
                if (board[row][col] != 0) {
                    for (int k = row + 1; k < SIZE; k++) {
                        if (board[k][col] != 0) {
                            if (board[row][col] == board[k][col]) {
                                board[row][col] *= 2;
                                board[k][col] = 0;
                                score += board[row][col];
                                moved = true;
                            }
                            break;
                        }
                    }
                }
            }

            // 移动方块
            for (int row = 0; row < SIZE - 1; row++) {
                if (board[row][col] == 0) {
                    for (int k = row + 1; k < SIZE; k++) {
                        if (board[k][col] != 0) {
                            board[row][col] = board[k][col];
                            board[k][col] = 0;
                            moved = true;
                            break;
                        }
                    }
                }
            }
        }

        if (moved) {
            addRandomTile();
            updateDisplay();
            checkGameOver();
        }
    }

    private void moveDown() {
        boolean moved = false;

        for (int col = 0; col < SIZE; col++) {
            // 合并相同数字
            for (int row = SIZE - 1; row > 0; row--) {
                if (board[row][col] != 0) {
                    for (int k = row - 1; k >= 0; k--) {
                        if (board[k][col] != 0) {
                            if (board[row][col] == board[k][col]) {
                                board[row][col] *= 2;
                                board[k][col] = 0;
                                score += board[row][col];
                                moved = true;
                            }
                            break;
                        }
                    }
                }
            }

            // 移动方块
            for (int row = SIZE - 1; row > 0; row--) {
                if (board[row][col] == 0) {
                    for (int k = row - 1; k >= 0; k--) {
                        if (board[k][col] != 0) {
                            board[row][col] = board[k][col];
                            board[k][col] = 0;
                            moved = true;
                            break;
                        }
                    }
                }
            }
        }

        if (moved) {
            addRandomTile();
            updateDisplay();
            checkGameOver();
        }
    }

    private void moveLeft() {
        boolean moved = false;

        for (int row = 0; row < SIZE; row++) {
            // 合并相同数字
            for (int col = 0; col < SIZE - 1; col++) {
                if (board[row][col] != 0) {
                    for (int k = col + 1; k < SIZE; k++) {
                        if (board[row][k] != 0) {
                            if (board[row][col] == board[row][k]) {
                                board[row][col] *= 2;
                                board[row][k] = 0;
                                score += board[row][col];
                                moved = true;
                            }
                            break;
                        }
                    }
                }
            }

            // 移动方块
            for (int col = 0; col < SIZE - 1; col++) {
                if (board[row][col] == 0) {
                    for (int k = col + 1; k < SIZE; k++) {
                        if (board[row][k] != 0) {
                            board[row][col] = board[row][k];
                            board[row][k] = 0;
                            moved = true;
                            break;
                        }
                    }
                }
            }
        }

        if (moved) {
            addRandomTile();
            updateDisplay();
            checkGameOver();
        }
    }

    private void moveRight() {
        boolean moved = false;

        for (int row = 0; row < SIZE; row++) {
            // 合并相同数字
            for (int col = SIZE - 1; col > 0; col--) {
                if (board[row][col] != 0) {
                    for (int k = col - 1; k >= 0; k--) {
                        if (board[row][k] != 0) {
                            if (board[row][col] == board[row][k]) {
                                board[row][col] *= 2;
                                board[row][k] = 0;
                                score += board[row][col];
                                moved = true;
                            }
                            break;
                        }
                    }
                }
            }

            // 移动方块
            for (int col = SIZE - 1; col > 0; col--) {
                if (board[row][col] == 0) {
                    for (int k = col - 1; k >= 0; k--) {
                        if (board[row][k] != 0) {
                            board[row][col] = board[row][k];
                            board[row][k] = 0;
                            moved = true;
                            break;
                        }
                    }
                }
            }
        }

        if (moved) {
            addRandomTile();
            updateDisplay();
            checkGameOver();
        }
    }

    private void checkGameOver() {
        // 检查是否有空位置
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 0) {
                    return;
                }
            }
        }

        // 检查是否有相邻的相同数字
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                int current = board[row][col];

                // 检查右边
                if (col < SIZE - 1 && board[row][col + 1] == current) {
                    return;
                }

                // 检查下边
                if (row < SIZE - 1 && board[row + 1][col] == current) {
                    return;
                }
            }
        }

        // 游戏结束
        gameOver = true;
        statusLabel.setText("游戏结束! 按R键重新开始");
    }

    private void updateDisplay() {
        // 更新分数
        scoreLabel.setText(String.valueOf(score));

        // 更新方块显示
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                int value = board[row][col];
                JLabel label = tileLabels[row][col];

                if (value == 0) {
                    label.setText("");
                    label.setBackground(TILE_COLORS[0]);
                } else {
                    label.setText(String.valueOf(value));

                    // 根据数值设置颜色
                    int index = (int) (Math.log(value) / Math.log(2));
                    if (index >= TILE_COLORS.length) {
                        index = TILE_COLORS.length - 1;
                    }
                    label.setBackground(TILE_COLORS[index]);

                    // 设置文字颜色
                    if (value <= 4) {
                        label.setForeground(TEXT_COLORS[0]);
                    } else {
                        label.setForeground(TEXT_COLORS[1]);
                    }

                    // 调整字体大小
                    if (value < 100) {
                        label.setFont(new Font("Arial", Font.BOLD, 32));
                    } else if (value < 1000) {
                        label.setFont(new Font("Arial", Font.BOLD, 28));
                    } else {
                        label.setFont(new Font("Arial", Font.BOLD, 24));
                    }
                }
            }
        }

        // 检查是否达到2048
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 2048) {
                    statusLabel.setText("恭喜! 你达到了2048! 可以继续游戏");
                }
            }
        }
    }

    public static void main(String[] args) {
        // 使用SwingUtilities确保线程安全
        SwingUtilities.invokeLater(() -> {
            try {
                // 设置系统外观
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }

            Game2048 game = new Game2048();
            game.setVisible(true);
        });
    }
}