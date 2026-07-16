import javax.swing.*;
import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new GraphFrame();
        });
    }
}

class GraphFrame extends JFrame {
    private static final int GRID_SIZE = 5;
    private static final int CELL_SIZE = 80;
    private int[][] weights;
    private List<int[]> greedyPath;
    private List<int[]> greedyVisited;
    private final Point start;
    private final Point end;
    private int currentGraph = 0;
    private int animationStep = 0;
    private Timer animationTimer;
    private JPanel graphPanel;
    private boolean canReachEnd = true;

    private static final int[][] VALID_GRAPH = {
            {5, 3, 7, 2, 4},
            {6, 2, 4, 8, 5},
            {4, 9, 3, 1, 6},
            {2, 6, 9, 4, 3},
            {7, 1, 5, 8, 2}
    };

    private static final int[][] INVALID_GRAPH = {
            {5, 3, 7, 2, 4},
            {6, 2, 4, 8, 5},
            {4, 9, 3, 1, 6},
            {2, 6, 9, -1, 3},
            {7, 1, 5, 8, -1}
    };

    GraphFrame() {
        setTitle("贪心算法 - 5x5网格最短路径 (只能向右和向上移动)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        weights = new int[GRID_SIZE][GRID_SIZE];
        greedyPath = new ArrayList<>();
        greedyVisited = new ArrayList<>();
        start = new Point(0, GRID_SIZE - 1);  // 左下角 (0,4)
        end = new Point(GRID_SIZE - 1, 0);    // 右上角 (4,0)

        loadGraph(0);

        graphPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawGraph(g);
            }
        };

        graphPanel.setPreferredSize(new Dimension(GRID_SIZE * CELL_SIZE + 100, GRID_SIZE * CELL_SIZE + 100));
        add(graphPanel, BorderLayout.CENTER);

        JPanel controlPanel = new JPanel(new FlowLayout());

        JButton validBtn = new JButton("有效图");
        validBtn.addActionListener(e -> {
            stopAnimation();
            currentGraph = 0;
            loadGraph(0);
            startAnimation();
        });

        JButton invalidBtn = new JButton("失效图（不可达）");
        invalidBtn.addActionListener(e -> {
            stopAnimation();
            currentGraph = 1;
            loadGraph(1);
            startAnimation();
        });

        JLabel infoLabel = new JLabel("提示: 贪心算法每次选择相邻格子中权重最小的格子（只能向右↑或向上→）");
        infoLabel.setForeground(Color.BLUE);

        controlPanel.add(validBtn);
        controlPanel.add(invalidBtn);
        controlPanel.add(infoLabel);
        add(controlPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);

        startAnimation();
    }

    private void stopAnimation() {
        if (animationTimer != null) {
            animationTimer.cancel();
            animationTimer = null;
        }
        animationStep = 0;
    }

    private void startAnimation() {
        stopAnimation();
        runGreedyAlgorithm();
        animationStep = 0;
        animationTimer = new Timer();
        animationTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                SwingUtilities.invokeLater(() -> {
                    if (animationStep < greedyVisited.size()) {
                        animationStep++;
                        graphPanel.repaint();
                    } else {
                        animationTimer.cancel();
                        animationTimer = null;
                        graphPanel.repaint();
                    }
                });
            }
        }, 0, 400);
    }

    private void loadGraph(int graphIndex) {
        if (graphIndex == 0) {
            for (int i = 0; i < GRID_SIZE; i++) {
                weights[i] = VALID_GRAPH[i].clone();
            }
            canReachEnd = true;
        } else {
            for (int i = 0; i < GRID_SIZE; i++) {
                weights[i] = INVALID_GRAPH[i].clone();
            }
            canReachEnd = false;
        }
        weights[start.y][start.x] = 0;
        weights[end.y][end.x] = 0;
    }

    private void runGreedyAlgorithm() {
        greedyPath.clear();
        greedyVisited.clear();

        boolean[][] visited = new boolean[GRID_SIZE][GRID_SIZE];
        int currentX = start.x;
        int currentY = start.y;

        greedyVisited.add(new int[]{currentX, currentY});
        visited[currentY][currentX] = true;

        // 只能向右（x+1）和向上（y-1）
        int[] dx = {1, 0};   // 右, 上
        int[] dy = {0, -1};

        int steps = 0;
        int maxSteps = GRID_SIZE * GRID_SIZE;

        while ((currentX != end.x || currentY != end.y) && steps < maxSteps) {
            int bestX = -1;
            int bestY = -1;
            int minWeight = Integer.MAX_VALUE;

            // 从右边和上边两个方向中选择权重最小的格子
            for (int dir = 0; dir < 2; dir++) {
                int nx = currentX + dx[dir];
                int ny = currentY + dy[dir];

                if (nx >= 0 && nx < GRID_SIZE && ny >= 0 && ny < GRID_SIZE
                        && !visited[ny][nx] && weights[ny][nx] >= 0) {
                    if (weights[ny][nx] < minWeight) {
                        minWeight = weights[ny][nx];
                        bestX = nx;
                        bestY = ny;
                    }
                }
            }

            // 如果没有可走的相邻格子，说明走进了死胡同
            if (bestX == -1) {
                canReachEnd = false;
                break;
            }

            // 移动到选中的格子
            currentX = bestX;
            currentY = bestY;
            greedyVisited.add(new int[]{currentX, currentY});
            visited[currentY][currentX] = true;
            steps++;
        }

        // 重建路径
        if (currentX == end.x && currentY == end.y) {
            canReachEnd = true;
            greedyPath.clear();
            greedyPath.addAll(greedyVisited);
        } else {
            canReachEnd = false;
            greedyPath.clear();
        }
    }

    private void drawGraph(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int offsetX = 50;
        int offsetY = 50;

        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                int x = offsetX + j * CELL_SIZE;
                int y = offsetY + i * CELL_SIZE;

                boolean isVisited = false;
                for (int step = 0; step < animationStep && step < greedyVisited.size(); step++) {
                    int[] pos = greedyVisited.get(step);
                    if (pos[0] == j && pos[1] == i) {
                        isVisited = true;
                        break;
                    }
                }

                boolean isFinalPath = false;
                if (animationStep >= greedyVisited.size()) {
                    for (int[] p : greedyPath) {
                        if (p[0] == j && p[1] == i) {
                            isFinalPath = true;
                            break;
                        }
                    }
                }

                boolean isInvalid = weights[i][j] < 0;

                if (i == start.y && j == start.x) {
                    g2.setColor(new Color(100, 200, 100));  // 起点绿色
                } else if (i == end.y && j == end.x) {
                    g2.setColor(new Color(200, 100, 100));  // 终点红色
                } else if (isFinalPath && animationStep >= greedyVisited.size()) {
                    g2.setColor(new Color(255, 200, 100));  // 最终路径橙色
                } else if (isVisited) {
                    g2.setColor(new Color(255, 255, 180));  // 每走一步的格子变成黄色
                } else if (isInvalid) {
                    g2.setColor(new Color(220, 200, 200));  // 障碍物浅灰色
                } else {
                    g2.setColor(Color.WHITE);
                }

                g2.fillRect(x, y, CELL_SIZE, CELL_SIZE);
                g2.setColor(Color.BLACK);
                g2.drawRect(x, y, CELL_SIZE, CELL_SIZE);

                if (weights[i][j] < 0) {
                    g2.setFont(new Font("Arial", Font.BOLD, 24));
                    g2.setColor(new Color(200, 100, 100));
                    g2.drawString("X", x + CELL_SIZE / 2 - 6, y + CELL_SIZE / 2 + 8);
                } else {
                    String weightStr = String.valueOf(weights[i][j]);
                    g2.setFont(new Font("Arial", Font.BOLD, 18));
                    g2.setColor(Color.BLACK);
                    FontMetrics fm = g2.getFontMetrics();
                    int textWidth = fm.stringWidth(weightStr);
                    g2.drawString(weightStr, x + CELL_SIZE / 2 - textWidth / 2, y + CELL_SIZE / 2 + 6);
                }
            }
        }

        // 绘制箭头指示贪心方向
        g2.setColor(new Color(255, 100, 100));
        g2.setStroke(new BasicStroke(2));
        for (int step = 0; step < greedyVisited.size() - 1 && step < animationStep - 1; step++) {
            int[] from = greedyVisited.get(step);
            int[] to = greedyVisited.get(step + 1);
            int x1 = offsetX + from[0] * CELL_SIZE + CELL_SIZE / 2;
            int y1 = offsetY + from[1] * CELL_SIZE + CELL_SIZE / 2;
            int x2 = offsetX + to[0] * CELL_SIZE + CELL_SIZE / 2;
            int y2 = offsetY + to[1] * CELL_SIZE + CELL_SIZE / 2;

            drawArrow(g2, x1, y1, x2, y2);
        }

        g2.setFont(new Font("Arial", Font.BOLD, 14));
        g2.setColor(Color.BLACK);
        g2.drawString("起点 (0,4): 绿色", offsetX, offsetY - 15);
        g2.drawString("终点 (4,0): 红色", offsetX + 150, offsetY - 15);

        if (animationStep < greedyVisited.size()) {
            g2.drawString("贪心探索: 黄色格子", offsetX + 300, offsetY - 15);
        } else {
            g2.drawString("贪心路径: 橙色", offsetX + 300, offsetY - 15);
        }

        // 显示结果
        int totalDist = 0;
        if (canReachEnd && animationStep >= greedyVisited.size()) {
            for (int[] pos : greedyPath) {
                totalDist += weights[pos[1]][pos[0]];
            }
            g2.drawString("贪心算法结果: 可达, 总距离 = " + totalDist, offsetX, offsetY + GRID_SIZE * CELL_SIZE + 20);
        } else if (!canReachEnd && animationStep >= greedyVisited.size()) {
            g2.drawString("贪心算法结果: 无法到达终点!", offsetX, offsetY + GRID_SIZE * CELL_SIZE + 20);
            g2.setColor(Color.RED);
            g2.drawString("失效图中的障碍物(-1)阻挡了所有路径", offsetX + 250, offsetY + GRID_SIZE * CELL_SIZE + 20);
        } else {
            g2.drawString("正在探索中...", offsetX, offsetY + GRID_SIZE * CELL_SIZE + 20);
        }

        // 显示当前步骤
        g2.setFont(new Font("Arial", Font.PLAIN, 12));
        if (animationStep < greedyVisited.size()) {
            g2.drawString("步骤: " + animationStep + " / " + greedyVisited.size(),
                    offsetX + GRID_SIZE * CELL_SIZE - 80, offsetY + GRID_SIZE * CELL_SIZE + 20);
        } else {
            g2.drawString("探索完成!",
                    offsetX + GRID_SIZE * CELL_SIZE - 80, offsetY + GRID_SIZE * CELL_SIZE + 20);
        }

        // 添加贪心算法说明
        g2.setFont(new Font("Arial", Font.ITALIC, 11));
        g2.setColor(Color.GRAY);
        g2.drawString("贪心策略: 每一步都从右边和上边中选择权重最小的格子",
                offsetX, offsetY + GRID_SIZE * CELL_SIZE + 45);
    }

    private void drawArrow(Graphics2D g2, int x1, int y1, int x2, int y2) {
        int arrowSize = 8;
        double angle = Math.atan2(y2 - y1, x2 - x1);
        int arrowX = (int) (x2 - arrowSize * Math.cos(angle));
        int arrowY = (int) (y2 - arrowSize * Math.sin(angle));

        g2.drawLine(x1, y1, x2, y2);

        int[] xPoints = new int[3];
        int[] yPoints = new int[3];
        xPoints[0] = arrowX;
        yPoints[0] = arrowY;
        xPoints[1] = (int) (arrowX - arrowSize * Math.cos(angle - Math.PI / 6));
        yPoints[1] = (int) (arrowY - arrowSize * Math.sin(angle - Math.PI / 6));
        xPoints[2] = (int) (arrowX - arrowSize * Math.cos(angle + Math.PI / 6));
        yPoints[2] = (int) (arrowY - arrowSize * Math.sin(angle + Math.PI / 6));

        g2.fillPolygon(xPoints, yPoints, 3);
    }
}