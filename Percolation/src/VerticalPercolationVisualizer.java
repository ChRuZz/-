public class VerticalPercolationVisualizer {
    public static void main(String[] args) {
        int n      = 20;
        double p   = 0.6;
        int trials = 10;

        // repeatedly created n-by-n matrices and display them using standard draw
        StdDraw.enableDoubleBuffering();
        for (int t = 0; t < trials; t++) {
            boolean[][] open = VerticalPercolation.random(n, p);
            StdDraw.clear();
            StdDraw.setPenColor(StdDraw.BLACK);
            VerticalPercolation.show(open, false);
            StdDraw.setPenColor(StdDraw.BOOK_LIGHT_BLUE);
            boolean[][] full = VerticalPercolation.flow(open);
            VerticalPercolation.show(full, true);
            StdDraw.show();
            StdDraw.pause(1000);
        }
    }
}

