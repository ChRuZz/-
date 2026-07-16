public class Turtle {
    private double x;
    private double y;
    private double a;

    public Turtle(double x0, double y0, double a0) {
        this.x = x0;
        this.y = y0;
        this.a = a0;
    }

    public void goForward(double step) {

        double old_x = x;
        double old_y = y;
        double dx = step * Math.cos(Math.toRadians(a));
        double dy = step * Math.sin(Math.toRadians(a));
        x = x + dx;
        y = y + dy;
        StdDraw.line(old_x, old_y, x, y);
    }

    public void turnLeft(double delta) {
        this.a += delta;
    }

    public void show() {
        StdDraw.show();
    }

    public static void main(String[] args) {

    }

}
