/******************************************************************************
 *  This data-driven program simulates motion in the universe defined
 *  by the standard input stream, increasing time at the rate on the
 *  command line.
 *
 *  %  java Universe 25000 < 4body.txt
 *
 ******************************************************************************/

/**
 * Universe类模拟一个N体系统
 * 从文件读取初始状态，根据牛顿力学模拟运动
 */
public class Universe {
    private Body[] bodies;      // 宇宙中的所有物体
    private int n;              // 物体数量
    private double radius;      // 宇宙半径（用于绘制）

    /**
     * 构造函数 - 从标准输入读取宇宙数据
     * 数据格式：
     * n              // 物体数量
     * radius         // 宇宙半径
     * rx ry vx vy m  // 每个物体的数据
     * ...
     */
    public Universe() {
        // 读取物体数量
        this.n = StdIn.readInt();

        // 读取宇宙半径并设置画布
        this.radius = StdIn.readDouble();
        StdDraw.setXscale(-radius, +radius);
        StdDraw.setYscale(-radius, +radius);

        // 初始化物体数组
        this.bodies = new Body[n];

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

        // 2. 更新每个物体的位置和速度
        for (int i = 0; i < n; i++) {
            bodies[i].move(forces[i], dt);
        }
    }

    /**
     * 绘制整个宇宙中的所有物体
     */
    public void draw() {
        // 清空画布
        StdDraw.clear();

        // 绘制所有物体
        for (int i = 0; i < n; i++) {
            // 根据质量设置物体大小
            double radius = 1.0e9 * Math.pow(bodies[i].getMass() / 3.0e28, 1.0/3.0);
            bodies[i].draw(radius);
        }

        // 显示
        StdDraw.show();
    }

    /**
     * 获取总能量（动能 + 势能）
     * @return 总能量
     */
    public double getTotalEnergy() {
        double totalEnergy = 0.0;

        // 计算所有物体的动能
        for (int i = 0; i < n; i++) {
            totalEnergy += bodies[i].kineticEnergy();
        }

        // 计算所有物体对之间的势能
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                totalEnergy += bodies[i].potentialEnergy(bodies[j]);
            }
        }

        return totalEnergy;
    }

    /**
     * 获取总动量
     * @return 动量向量
     */
    public Vector getTotalMomentum() {
        double[] momentumData = {0.0, 0.0};
        Vector totalMomentum = new Vector(momentumData);

        for (int i = 0; i < n; i++) {
            // 动量 = 质量 × 速度
            Vector momentum = bodies[i].getVelocity().scale(bodies[i].getMass());
            totalMomentum = totalMomentum.plus(momentum);
        }

        return totalMomentum;
    }

    /**
     * 获取物体数量
     */
    public int getNumberOfBodies() {
        return n;
    }

    /**
     * 主方法 - 模拟宇宙运动
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        // 创建宇宙
        Universe newton = new Universe();

        // 设置时间量子
        double dt = 25000.0; // 时间间隔，单位：秒

        // 启用双缓冲
        StdDraw.enableDoubleBuffering();

        // 动画主循环
        int frameCount = 0;
        while (true) {
            // 更新时间
            newton.increaseTime(dt);

            // 绘制宇宙
            newton.draw();

            // 控制帧率
            StdDraw.pause(20);

            // 每100帧显示一次状态信息（可选）
            frameCount++;
            if (frameCount % 100 == 0) {
                System.out.printf("Frame: %d, Total Energy: %.2e, Momentum: %.2e%n",
                        frameCount, newton.getTotalEnergy(), newton.getTotalMomentum().magnitude());
            }
        }
    }
}