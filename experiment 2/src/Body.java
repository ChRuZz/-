/******************************************************************************
 *  Implementation of a 2D Body with a position（位置）, velocity（速度） and mass（质量）.
 ******************************************************************************/

public class Body {
    private Vector r;        // 位置向量
    private Vector v;        // 速度向量
    private double mass;     // 质量
    private final double G = 6.67e-11; // 万有引力常数

    /**
     * 构造函数
     * @param r 位置向量
     * @param v 速度向量
     * @param mass 质量
     */
    public Body(Vector r, Vector v, double mass) {
        this.r = r;
        this.v = v;
        this.mass = mass;
    }

    /**
     * 在作用力F条件下，移动dt个时间
     * 遵循牛顿第二定律: F = ma
     * @param f 作用力向量
     * @param dt 时间间隔
     */
    public void move(Vector f, double dt) {
        // 1. 计算加速度: a = F/m
        Vector a = f.scale(1.0 / mass);

        // 2. 更新速度: v1 = v0 + a*dt
        Vector deltaV = a.scale(dt);
        this.v = this.v.plus(deltaV);

        // 3. 更新位置: r1 = r0 + v1*dt
        Vector deltaR = this.v.scale(dt);
        this.r = this.r.plus(deltaR);
    }

    /**
     * 计算当前物体受到另一个物体b的引力
     * 遵循牛顿万有引力定律: F = G * m1 * m2 / r²
     * @param b 另一个物体
     * @return 引力向量
     */
    public Vector forceFrom(Body b) {
        // 计算位移向量
        Vector delta = b.r.minus(this.r);
        double distance = delta.magnitude();

        // 避免除以零（当两个物体重合时）
        if (distance == 0.0) {
            return new Vector(new double[]{0.0, 0.0});
        }

        // 计算引力大小: F = G * m1 * m2 / r²
        double forceMagnitude = G * this.mass * b.mass / (distance * distance);

        // 计算单位方向向量
        Vector direction = delta.direction();

        // 返回引力向量（方向从当前物体指向b物体）
        return direction.scale(forceMagnitude);
    }

    /**
     * 画出物体当前位置（使用默认大小）
     */
    public void draw() {
        StdDraw.filledCircle(r.cartesian(0), r.cartesian(1), 1.0e9); // 默认半径
    }

    /**
     * 画出物体当前位置（使用指定大小）
     * @param penRadius 绘制半径
     */
    public void draw(double penRadius) {
        StdDraw.filledCircle(r.cartesian(0), r.cartesian(1), penRadius);
    }

    /**
     * 获取位置向量
     */
    public Vector getPosition() {
        return r;
    }

    /**
     * 获取速度向量
     */
    public Vector getVelocity() {
        return v;
    }

    /**
     * 获取质量
     */
    public double getMass() {
        return mass;
    }

    /**
     * 计算当前物体到另一个物体的距离
     */
    public double distanceTo(Body b) {
        return this.r.minus(b.r).magnitude();
    }

    /**
     * 获取物体动能: KE = 0.5 * m * v²
     */
    public double kineticEnergy() {
        double speed = v.magnitude();
        return 0.5 * mass * speed * speed;
    }

    /**
     * 获取两个物体之间的势能: PE = -G * m1 * m2 / r
     */
    public double potentialEnergy(Body b) {
        double distance = distanceTo(b);
        if (distance == 0.0) {
            return 0.0;
        }
        return -G * mass * b.mass / distance;
    }
}