public class Main {
    public static void main(String[] args) {
        // 示例：初始化两个可以相乘的矩阵
        int[][] a = {
                {1, 2, 3},
                {4, 5, 6}
        };

        int[][] b = {
                {7, 8},
                {9, 10},
                {11, 12}
        };
        int[][] c ={
                {0,0},
                {0,0},
        };
        for(int i = 0; i < a.length; i++){
            for(int j = 0; j < a[i].length; j++) {
                for (int k = 0; k < a[i][j]; k++) {
                    c[i][j] += a[i][k] + b[k][j];
                }
            }
        }
        for(int i = 0; i < a.length; i++){
            for(int j = 0; j < a[i].length; j++) {
                System.out.print(c[i][j] + " ");
                System.out.print(" ");
            }
        }
        // TODO: 在这里编写代码，实现矩阵乘法
    }
}
