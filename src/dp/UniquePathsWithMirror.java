package dp;

import java.util.Arrays;

public class UniquePathsWithMirror {
    private static final int MOD = 1_000_000_007;
    public int uniquePaths(int[][] grid){
        int m = grid.length;
        int n = grid[0].length;
        int[][][] memo = new int[m][n][2];
        for (int[][] nums : memo) {
            for (int[] row : nums) {
                Arrays.fill(row, -1);
            }
        }
        return dfs(m-1, n-1, 0, memo, grid);
    }

    private int dfs(int r, int c, int k, int[][][] memo, int[][] grid) {
        if (r==0 && c==0){
            return 1;
        }
        if (r<0 || c<0){
            return 0;
        }
        if (memo[r][c][k] != -1){
            return memo[r][c][k];
        }
        int res;
        if (grid[r][c] == 0){
            res = (dfs(r-1, c, 1, memo, grid) + dfs(r, c-1, 0, memo, grid)) % MOD;
        }else if (k == 0){
            res = dfs(r-1, c, 1, memo, grid);
        }else {
            // 从下边来
            res = dfs(r, c-1, 0, memo, grid);
        }

        return memo[r][c][k] = res;
    }
}
