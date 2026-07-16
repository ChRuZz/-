import java.awt.*;
public static void drawNgon (Turtle t) {
    int n = 5;
    double angle = 360.0 / n;
    double step  = Math.sin(Math.toRadians(180.0/n));   // sin(pi/n)
    for (int i = 0; i < 10*n; i++) {
        t.goForward(step);
        t.turnLeft(angle);
    }

}

public static void main(String[] args) {

    Turtle turtle1 = new ColorTurtle(0.5, 0.0, 180.0/5, Color.RED);

    Turtle turtle2 = new RandomColorTurtle(0.5, 0.0, 180.0/5, Color.RED);

    drawNgon(turtle2);
}
