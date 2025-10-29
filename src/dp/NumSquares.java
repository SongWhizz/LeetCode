package dp;

import java.util.Arrays;

public class NumSquares {

    public int numSquares(int n){
        int[][] memo = new int[101][10001];
        for (int[] arr : memo) {
            Arrays.fill(arr, -1);
        }
        return dfs((int)Math.sqrt(n), n, memo);
    }

    private int dfs(int i, int target, int[][] memo) {
        if (i == 0){
            return target==0 ? 0 : Integer.MAX_VALUE;
        }

        if (memo[i][target] != -1){
            return memo[i][target];
        }

        if (target < i*i){
            return memo[i][target] = dfs(i-1, target, memo);
        }

        return memo[i][target] = Math.max(dfs(i-1, target, memo), dfs(i, target-i*i, memo)+1);
    }


}
