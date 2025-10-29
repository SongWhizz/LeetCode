package dp;

public class MaxProductPath {
    public int maxProductPath(int[][] grid){
        final int MOD = 1000000000+7;
        int m = grid.length;
        int n = grid[0].length;
        long[][] maxProduct = new long[m][n];
        long[][] minProduct = new long[m][n];

        maxProduct[0][0] = minProduct[0][0] = grid[0][0];
        for (int j = 1; j < n; j++) {
            maxProduct[0][j] = minProduct[0][j] = maxProduct[0][j-1] * grid[0][j];
        }

        for (int i = 1; i < m; i++) {
            maxProduct[i][0] = minProduct[i][0] = maxProduct[i-1][0] * grid[i][0];
        }

        for (int i = 1; i < m; i++) {
            for (int j = 1; j < n; j++) {
                if (grid[i][j] < 0){
                    maxProduct[i][j] = Math.min(minProduct[i-1][j], minProduct[i][j-1]) * grid[i][j];
                    minProduct[i][j] = Math.max(maxProduct[i-1][j], maxProduct[i][j-1]) * grid[i][j];
                }else {
                    maxProduct[i][j] = Math.max(maxProduct[i-1][j], maxProduct[i][j-1]) * grid[i][j];
                    minProduct[i][j] = Math.min(minProduct[i-1][j], minProduct[i][j-1]) * grid[i][j];
                }
            }
        }

        if (maxProduct[m-1][n-1] < 0){
            return -1;
        }else {
            return (int) (maxProduct[m-1][n-1] % MOD);
        }
    }
}
