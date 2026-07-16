public class Barnsley {

    public static void main(String[] args) {
        int n = 30000;       // number of points to draw
        StdDraw.setScale(-0.1, 1.1);              // leave a 10% border
        StdDraw.clear(StdDraw.BOOK_LIGHT_BLUE);   // background color
        StdDraw.setPenColor(0, 114, 0);           // a shade of green

        // starting point
        double x = 0.5;
        double y = 0.0;

        // repeated choose one of four update rules at random
        for (int i = 0; i < n; i++) {
            double r = StdRandom.uniformDouble(0.0, 1.0);
            double newX, newY;

            if (r <= 0.01) {
                // 1% 茎干 (stem)
                newX = 0.50;
                newY = 0.16 * y;
            } else if (r <= 0.08) {
                // 7% 左侧大叶片 (largest left leaflet)
                newX = 0.20 * x - 0.26 * y + 0.400;
                newY = 0.23 * x + 0.22 * y - 0.045;
            } else if (r <= 0.15) {
                // 7% 右侧大叶片 (largest right leaflet)
                newX = -0.15 * x + 0.28 * y + 0.575;
                newY = 0.26 * x + 0.24 * y - 0.086;
            } else {
                // 85% 主体及逐渐缩小的叶片 (main/smaller leaflets)
                newX = 0.85 * x + 0.04 * y + 0.075;
                newY = -0.04 * x + 0.85 * y + 0.180;
            }

            // 更新坐标
            x = newX;
            y = newY;

            // 绘制点
            StdDraw.point(x, y);
        }
    }
}
