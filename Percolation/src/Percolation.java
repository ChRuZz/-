/******************************************************************************

 *  % more test5.txt
 *  5 5
 *  0 1 1 0 1
 *  0 0 1 1 1
 *  1 1 0 1 1
 *  1 0 0 0 1
 *  0 1 1 1 1
 *
 *  % java Percolation < test5.txt
 *  5 5
 *  0 1 1 0 1
 *  0 0 1 1 1
 *  0 0 0 1 1
 *  0 0 0 0 1
 *  0 1 1 1 1
 *  true
 *
 *  % more testD.txt
 *  8 8
 *  0 0 0 1 1 1 0 1
 *  1 1 1 0 0 1 1 1
 *  1 0 1 0 0 1 0 0
 *  1 0 1 1 1 1 0 1
 *  1 0 0 1 0 1 0 0
 *  1 1 0 1 0 0 1 0
 *  0 1 1 0 0 1 1 1
 *  0 0 1 0 0 0 0 0
 *
 *  % java Percolation < testD.txt
 *  8 8
 *  0 0 0 1 1 1 0 1
 *  1 1 1 0 0 1 1 1
 *  1 0 1 0 0 1 0 0
 *  1 0 1 1 1 1 0 0
 *  1 0 0 1 0 1 0 0
 *  1 1 0 1 0 0 0 0
 *  0 1 1 0 0 0 0 0
 *  0 0 1 0 0 0 0 0
 *  true
 *
 ******************************************************************************/

public class Percolation {

    // given an n-by-n matrix of open sites, return an n-by-n matrix
    // of sites reachable from the top
    public static boolean[][] flow(boolean[][] isOpen) {
        int n = isOpen.length;
        boolean[][] isFull = new boolean[n][n];
        //每遍历完一次改变boolean状态
        boolean change;
        //第一行空的位置
        for (int j = 0; j < n; j++) {
            if (isOpen[0][j]) {
                isFull[0][j] = true;
            }
        }
        do {
            change = false;
            //遍历所有
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    // 如果位置开放但还没有充满水
                    if (isOpen[i][j] && !isFull[i][j]) {
                        // 检查三个相邻方向是否有水
                        boolean hasWaterNeighbor = false;

                        // 检查下方
                        if (i > 0 && isFull[i-1][j]) {
                            hasWaterNeighbor = true;
                        }
                        // 检查左方
                        if (j > 0 && isFull[i][j-1]) {
                            hasWaterNeighbor = true;
                        }
                        // 检查右方
                        if (j < n-1 && isFull[i][j+1]) {
                            hasWaterNeighbor = true;
                        }

                        // 如果有充满水，则当前位置也充满水
                        if (hasWaterNeighbor) {
                            isFull[i][j] = true;
                            change = true;
                        }
                    }
                }
            }
        }
        // 没有新变化时终止
        while (change);
        return isFull;
    }

    // does the system percolate?
    public static boolean percolates(boolean[][] isOpen) {
        boolean[][] isFull = flow(isOpen);
        int n = isOpen.length;

        // 检查最后一行是否有任何充满水的位置
        for (int j = 0; j < n; j++) {
            if (isFull[n-1][j]) {
                return true;
            }
        }
        return false;
    }

    // draw the n-by-n boolean matrix to standard draw
    public static void show(boolean[][] a, boolean which) {
        int n = a.length;
        StdDraw.setXscale(-1, n);
        StdDraw.setYscale(-1, n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (a[i][j] == which) {
                    StdDraw.filledSquare(j, n-i-1, 0.5);
                }
            }
        }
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

//     test client
    public static void main(String[] args) {
//        boolean[][] isOpen = StdArrayIO.readBoolean2D();
//        StdArrayIO.print(flow(isOpen));
//        StdOut.println(percolates(isOpen));
    }

}