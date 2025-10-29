package dp;

import java.util.Arrays;

public class MinFallingPathSum {
    public int minFallingPathSum(int[][] matrix){
        int n = matrix.length;
        int[][] memo = new int[n][n];
        for (int[] num : memo) {
            Arrays.fill(num, Integer.MIN_VALUE);
        }
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            ans = Math.min(ans, dfs(n-1, i, memo, matrix));
        }
        return ans;
    }

    private int dfs(int r, int c, int[][] memo, int[][] matrix) {
        if (c<0 || c>=matrix.length){
            return Integer.MAX_VALUE;
        }
        if (r == 0){
            return matrix[0][c];
        }
        if (memo[r][c] != Integer.MIN_VALUE){
            return memo[r][c];
        }
        return memo[r][c] = Math.min(Math.min(dfs(r-1, c, memo, matrix), dfs(r-1, c-1, memo, matrix)), dfs(r-1, c+1, memo, matrix)) + matrix[r][c];
    }
}
