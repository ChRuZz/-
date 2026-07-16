import java.awt.*;

public class Ball {

    private double x;
    private double y;
    private double radius;
    private double vx;
    private double vy;

    public Ball() {
        this.x = StdRandom.uniformDouble(-1, 1);
        this.y = StdRandom.uniformDouble(-1, 1);
        vx = StdRandom.uniformDouble(-0.015, 0.015);
        vy = StdRandom.uniformDouble(-0.015, 0.015);
        radius = StdRandom.uniformDouble(0.025, 0.075);

    }

    public void move() {
        x += vx;
        y += vy;
        if (Math.abs(x + vx) + radius > 1.0) {
            vx = -vx;
            if (x > 0) {
                x = 1.0 - radius;  // 右边界
            } else {
                x = -1.0 + radius; // 左边界
            }
        }
        if (Math.abs(y + vy) + radius > 1.0) {
            vy = -vy;
            if (y > 0) {
                y = 1.0 - radius;  // 上边界
            } else {
                y = -1.0 + radius; // 下边界
            }
        }
    }


    public void draw() {
        StdDraw.filledCircle(x, y, radius);
    }
}