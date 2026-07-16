public class VerticalPercolation {

    // given an n-by-n matrix of open sites, return an n-by-n matrix
    // of sites reachable from the top via a vertical path of open sites
    public static boolean[][] flow(boolean[][] isOpen) {
        int n = isOpen.length;
        boolean[][] isFull = new boolean[n][n];

        // 第一行开放位置都充满水
        for (int j = 0; j < n; j++) {
            if (isOpen[0][j]) {
                isFull[0][j] = true;
            }
        }

        // 只考虑从上到下的垂直路径
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // 如果当前位置开放且正上方位置充满水，则当前位置也充满水
                if (isOpen[i][j] && isFull[i-1][j]) {
                    isFull[i][j] = true;
                }
            }
        }

        return isFull;
    }

    // does the system percolate?
    public static boolean percolates(boolean[][] isOpen) {
        boolean[][] isFull = flow(isOpen);
        int n = isOpen.length;

        // 检查最后一行是否有充满水的位置
        for (int j = 0; j < n; j++) {
            if (isFull[n-1][j]) {
                return true;
            }
        }
        return false;
    }

    // return a random n-by-n boolean matrix, where each entry is
    // true with probability p
    public static boolean[][] random(int n, double p) {
        boolean[][] isOpen = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                isOpen[i][j] = StdRandom.bernoulli(p);
            }
        }
        return isOpen;
    }

    // draw the n-by-n boolean matrix to standard draw
    // examples: show(isOpen, true)
    public static void show(boolean[][] a, boolean which) {
        int n = a.length;
        StdDraw.setXscale(-1, n);
        StdDraw.setYscale(-1, n);
        for (int i = 0; i < n; i++)
        {   for (int j = 0; j < n; j++)
            {       if (a[i][j] == which)
                        {StdDraw.filledSquare(j, n-i-1, 0.5);}
            }

        }

    }

    // test client
    public static void main(String[] args) {
        boolean[][] isOpen = StdArrayIO.readBoolean2D();
        StdArrayIO.print(flow(isOpen));
        StdOut.println(percolates(isOpen));
    }
}
