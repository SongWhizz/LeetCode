package dp;

import java.util.Arrays;

public class UniquePathsWithObstacles {
    public int uniquePathsWithObstacles(int[][] obstacleGrid){
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int[][] f = new int[m+1][n+1];
        f[0][1] = 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (obstacleGrid[i][j] == 0){
                    f[i+1][j+1] = f[i][j+1] + f[i+1][j];
                }
            }
        }
        return f[m][n];
    }
}
