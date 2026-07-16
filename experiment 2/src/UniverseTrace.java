import java.awt.Color;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

/**
 * UniverseTrace类模拟一个N体系统，并显示运动轨迹
 * 黑色球体，白色轨迹，灰色背景
 * 轨迹不会消失
 */
public class UniverseTrace {
    private Body[] bodies;               // 宇宙中的所有物体
    private int n;                       // 物体数量
    private double radius;               // 宇宙半径
    private ArrayList<Queue<Vector>> trajectories;  // 每个物体的轨迹点
    private final int MAX_TRAIL_LENGTH = 1000; // 最大轨迹长度（轨迹不会消失）
    private final Color BACKGROUND_COLOR = new Color(156, 156, 156); // 灰色背景
    private final Color BALL_COLOR = Color.BLACK;   // 球体颜色
    private final Color TRAIL_COLOR = Color.WHITE;  // 轨迹颜色

    /**
     * 构造函数 - 从标准输入读取宇宙数据
     */
    public UniverseTrace() {
        // 读取物体数量
        this.n = StdIn.readInt();

        // 读取宇宙半径并设置画布
        this.radius = StdIn.readDouble();
        StdDraw.setXscale(-radius, +radius);
        StdDraw.setYscale(-radius, +radius);
        StdDraw.clear(BACKGROUND_COLOR); // 灰色背景

        // 初始化物体数组
        this.bodies = new Body[n];

        // 初始化轨迹存储
        this.trajectories = new ArrayList<>();

        // 读取每个物体的数据
        for (int i = 0; i < n; i++) {
            // 读取位置、速度、质量
            double rx = StdIn.readDouble();
            double ry = StdIn.readDouble();
            double vx = StdIn.readDouble();
            double vy = StdIn.readDouble();
            double mass = StdIn.readDouble();

            // 创建位置和速度向量
            double[] positionData = {rx, ry};
            double[] velocityData = {vx, vy};
            Vector r = new Vector(positionData);
            Vector v = new Vector(velocityData);

            // 创建物体
            bodies[i] = new Body(r, v, mass);

            // 初始化该物体的轨迹队列
            trajectories.add(new LinkedList<>());
        }
    }

    /**
     * 计算时间增量dt内宇宙的运动
     * @param dt 时间间隔
     */
    public void increaseTime(double dt) {
        // 1. 为每个物体计算总力
        Vector[] forces = new Vector[n];

        for (int i = 0; i < n; i++) {
            // 初始化合力为零向量
            double[] zeroData = {0.0, 0.0};
            forces[i] = new Vector(zeroData);

            // 计算来自其他所有物体的引力
            for (int j = 0; j < n; j++) {
                if (i != j) {
                    Vector force = bodies[i].forceFrom(bodies[j]);
                    forces[i] = forces[i].plus(force);
                }
            }
        }

        // 2. 更新每个物体的位置和速度，并记录轨迹
        for (int i = 0; i < n; i++) {
            // 保存当前位置到轨迹（移动前）
            addTrajectoryPoint(i, bodies[i].getPosition());

            // 更新物体位置
            bodies[i].move(forces[i], dt);
        }
    }

    /**
     * 添加轨迹点
     * @param bodyIndex 物体索引
     * @param position 位置向量
     */
    private void addTrajectoryPoint(int bodyIndex, Vector position) {
        Queue<Vector> trail = trajectories.get(bodyIndex);

        // 添加新点
        trail.add(position);

        // 限制轨迹长度（防止内存无限增长）
        if (trail.size() > MAX_TRAIL_LENGTH) {
            trail.poll(); // 移除最旧的点
        }
    }

    /**
     * 绘制整个宇宙（包括轨迹）
     */
    public void draw() {
        // 清空画布为灰色背景
        StdDraw.clear(BACKGROUND_COLOR);

        // 首先绘制所有轨迹（在球体下方）
        drawTrails();

        // 然后绘制所有黑色球体（在轨迹上方）
        for (int i = 0; i < n; i++) {
            // 根据质量设置物体大小
            double bodyRadius = 2.0e9 * Math.pow(bodies[i].getMass() / 3.0e28, 1.0/3.0);

            // 设置球体颜色为黑色
            StdDraw.setPenColor(BALL_COLOR);
            StdDraw.setPenRadius(0.01); // 用于填充

            // 绘制黑色球体
            double x = bodies[i].getPosition().cartesian(0);
            double y = bodies[i].getPosition().cartesian(1);
            StdDraw.filledCircle(x, y, bodyRadius);

            // 可选：添加白色边框，使球体更清晰
            StdDraw.setPenColor(Color.WHITE);
            StdDraw.setPenRadius(0.001);
            StdDraw.circle(x, y, bodyRadius);
        }

        // 显示
        StdDraw.show();
    }

    /**
     * 绘制所有轨迹
     */
    private void drawTrails() {
        // 遍历所有物体
        for (int i = 0; i < n; i++) {
            Queue<Vector> trail = trajectories.get(i);

            if (trail.size() < 2) {continue;}

            // 计算该物体球的大小
            double bodyRadius = 2.0e9 * Math.pow(bodies[i].getMass() / 3.0e28, 1.0/3.0);

            // === 修改部分：在轨迹上绘制黑色轮廓 ===

            // 1. 首先绘制白色轨迹线
            StdDraw.setPenColor(Color.WHITE);
            StdDraw.setPenRadius(bodyRadius / radius); // 轨迹宽度等于球半径

            Vector[] points = trail.toArray(new Vector[0]);

            // 2. 绘制轨迹线段
            for (int j = 1; j < points.length; j++) {
                double x1 = points[j-1].cartesian(0);
                double y1 = points[j-1].cartesian(1);
                double x2 = points[j].cartesian(0);
                double y2 = points[j].cartesian(1);
                StdDraw.line(x1, y1, x2, y2);
            }

            // 3. 在轨迹的关键位置（每隔一定间隔）绘制黑色球体轮廓
            StdDraw.setPenColor(Color.BLACK);
            StdDraw.setPenRadius(bodyRadius * 0.01/ radius); // 黑色边框较细

            // 每隔3个轨迹点绘制一个黑色轮廓
            for (int j = 0; j < points.length; j += 3) {
                double x = points[j].cartesian(0);
                double y = points[j].cartesian(1);

                // 绘制黑色圆环（轮廓）
                StdDraw.circle(x, y, bodyRadius);
            }
        }
    }

    /**
     * 清除所有轨迹
     */
    public void clearTrails() {
        for (int i = 0; i < n; i++) {
            trajectories.get(i).clear();
        }
        System.out.println("所有轨迹已清除！");
    }

    /**
     * 获取总能量
     */
    public double getTotalEnergy() {
        double totalEnergy = 0.0;

        for (int i = 0; i < n; i++) {
            totalEnergy += bodies[i].kineticEnergy();
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                totalEnergy += bodies[i].potentialEnergy(bodies[j]);
            }
        }

        return totalEnergy;
    }

    /**
     * 获取总动量
     */
    public Vector getTotalMomentum() {
        double[] momentumData = {0.0, 0.0};
        Vector totalMomentum = new Vector(momentumData);

        for (int i = 0; i < n; i++) {
            Vector momentum = bodies[i].getVelocity().scale(bodies[i].getMass());
            totalMomentum = totalMomentum.plus(momentum);
        }

        return totalMomentum;
    }

    /**
     * 显示系统信息
     */
    public void displayInfo() {
        System.out.println("=== 宇宙系统信息 ===");
        System.out.println("物体数量: " + n);
        System.out.println("宇宙半径: " + radius);
        System.out.println("总能量: " + getTotalEnergy());
        System.out.println("总动量大小: " + getTotalMomentum().magnitude());

        for (int i = 0; i < n; i++) {
            Vector pos = bodies[i].getPosition();
            Vector vel = bodies[i].getVelocity();
            double mass = bodies[i].getMass();
            System.out.printf("物体 %d: 位置(%.2e, %.2e), 速度(%.2e, %.2e), 质量%.2e%n",
                    i, pos.cartesian(0), pos.cartesian(1),
                    vel.cartesian(0), vel.cartesian(1), mass);
        }
    }

    /**
     * 主方法 - 模拟宇宙运动
     */
    public static void main(String[] args) {
        // 创建带轨迹的宇宙
        UniverseTrace universe = new UniverseTrace();

        // 设置时间量子
        double dt = 25000.0; // 时间间隔，单位：秒

        // 启用双缓冲
        StdDraw.enableDoubleBuffering();

        // 显示初始信息
        universe.displayInfo();
        System.out.println("\n按 'c' 键清除轨迹");
        System.out.println("按 'i' 键显示信息");
        System.out.println("按 ESC 键退出");

        // 动画主循环
        int frameCount = 0;
        boolean running = true;

        while (running) {
            // 更新时间
            universe.increaseTime(dt);

            // 绘制宇宙
            universe.draw();

            // 控制帧率
            StdDraw.pause(30); // 约33FPS

            // 处理键盘事件
            if (StdDraw.hasNextKeyTyped()) {
                char key = StdDraw.nextKeyTyped();

                switch (key) {
                    case 'c':
                    case 'C':
                        universe.clearTrails();
                        break;

                    case 'i':
                    case 'I':
                        universe.displayInfo();
                        break;

                    case 27: // ESC键
                        running = false;
                        System.out.println("程序退出");
                        break;
                }
            }

            // 每100帧显示一次状态信息
            frameCount++;
            if (frameCount % 100 == 0) {
                System.out.printf("Frame: %d, Total Energy: %.2e%n",
                        frameCount, universe.getTotalEnergy());
            }
        }

        System.exit(0);
    }
}