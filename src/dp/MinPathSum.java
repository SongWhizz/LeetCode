package dp;

import java.util.Arrays;
import java.util.Map;

public class MinPathSum {
    public int minPathSum(int[][] grid){
        int m = grid.length;
        int n = grid[0].length;
        int[][] f = new int[m+1][n+1];
        Arrays.fill(f[0], Integer.MAX_VALUE);
        for (int i = 0; i < m; i++) {
            f[i][0] = Integer.MAX_VALUE;
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i==0 && j==0){
                    f[i+1][j+1] = grid[i][j];
                }else {
                    f[i+1][j+1] = Math.min(f[i+1][j], f[i][j+1]) + grid[i][j];
                }
            }
        }

        return f[m][n];
    }

}
