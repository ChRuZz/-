public class PercolationTester {

    public static void visualize(int n, double p, int trials) {
        StdDraw.enableDoubleBuffering();
        for (int t = 0; t < trials; t++) {
            boolean[][] open = Percolation.random(n, p);
            StdDraw.clear();
            StdDraw.setPenColor(StdDraw.BLACK);
            Percolation.show(open, false);
            StdDraw.setPenColor(StdDraw.BOOK_LIGHT_BLUE);
            boolean[][] full = Percolation.flow(open);
            Percolation.show(full, true);
            StdDraw.show();
            StdDraw.pause(1000);
        }
    }

    public static double evaluate(int n, double p, int trials) {
        int count = 0;
        for (int t = 0; t < trials; t++) {
            boolean[][] isOpen = Percolation.random(n, p);
            if (Percolation.percolates(isOpen))
            {count++;}
        }
        return (double) count / trials;
    }


    public static void curve(int n, double x0, double y0, double x1, double y1) {
        double gap = 0.01;
        double err = 0.0025;
        int trials = 10000;
        double xm = (x0 + x1) / 2;
        double ym = (y0 + y1) / 2;
        double fxm = evaluate(n, xm, trials);
        if (x1 - x0 < gap || Math.abs(ym - fxm) < err) {
            StdDraw.line(x0, y0, x1, y1);
            return;
        }
        curve(n, x0, y0, xm, fxm);
        StdDraw.filledCircle(xm, fxm, 0.005);
        curve(n, xm, fxm, x1, y1);
    }

    public static void main(String[] args) {

        visualize(20, 0.6, 10);


        double p = evaluate(32, 0.5, 10000);
        System.out.println(p);


         StdDraw.setScale(-0.05, 1.05);
         curve(20, 0.0, 0.0, 1.0, 1.0);
         StdDraw.setPenColor(StdDraw.BOOK_LIGHT_BLUE);
         StdDraw.line(0.593, 0, 0.593, 1.0);

    }

}