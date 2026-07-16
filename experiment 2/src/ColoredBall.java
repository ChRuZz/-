import java.awt.*;

public class ColoredBall extends Ball {
    private Color color;

    public ColoredBall() {
        super();  // 调用父类构造函数
        // 生成随机颜色
        this.color = new Color(
                StdRandom.uniformInt(0, 256),
                StdRandom.uniformInt(0, 256),
                StdRandom.uniformInt(0, 256)
        );
    }


    @Override
    public void draw() {
        Color originalColor = StdDraw.getPenColor();
        StdDraw.setPenColor(color);
        super.draw();
        StdDraw.setPenColor(originalColor);
    }
}