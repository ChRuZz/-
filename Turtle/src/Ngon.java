//import java.awt.*;
//
//public class Ngon {
//    public static void main(String[] args) {
//        int n = 5;
//        double angle = 360.0 / n;
//        double step  = Math.sin(Math.toRadians(180.0/n));   // sin(pi/n)
//        ColorTurtle turtle = new ColorTurtle(0.5, 0.0, 180.0/n, Color.GREEN); // 改写成ColorTurtle
//        for (int i = 0; i < 10*n; i++) {
//            turtle.goForward(step);
//            turtle.turnLeft(angle);
//        }
//    }
//}