package dp;

import java.util.Arrays;

public class MinCostClimbingStairs {

//    public int minCostClimbingStairs(int[] cost){
//        int n = cost.length;
//        int[] memo = new int[n+1];
//        Arrays.fill(memo, -1);
//        return dfs(n, memo, cost);
//    }
//
//    private int dfs(int i, int[] memo, int[] cost) {
//        if (i <= 1){
//            return 0;
//        }
//
//        if (memo[i] != -1){
//            return memo[i];
//        }
//
//        int res1 = dfs(i-1, memo, cost);
//        int res2 = dfs(i-2, memo, cost);
//        return memo[i] = Math.min(res1, res2);
//    }

    public int minCostClimbingStairs(int[] cost){
        int n = cost.length;
        int[] f = new int[n+1];
        for (int i = 2; i < n; i++) {
            f[i] = Math.min(f[i-1] + cost[i-1], f[i-2] + cost[i-2]);
        }
        return f[n];
    }
}
