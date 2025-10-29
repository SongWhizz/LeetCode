package dp;

import java.util.Arrays;

public class FindTargetSumWays {
    public int findTargetSumWays(int[] nums, int target){
        int s = 0;
        for (int x : nums) {
            s += x;
        }

        s -= Math.abs(target);
        if (s < 0 || s%2 == 1){
            return 0;
        }

        int m = s/2;
        int n = nums.length;
        int[][] memo = new int[m][n];
        for (int[] arr : memo) {
            Arrays.fill(arr, -1);
        }
        return dfs(n-1, m, memo, nums);
    }

    private int dfs(int i, int j, int[][] memo, int[] nums) {
        if (i < 0){
            return j == 0 ? 1 : 0;
        }
        if (memo[i][j] != -1){
            return memo[i][j];
        }
        int res = dfs(i-1, j, memo, nums); //不选
        if (j >= nums[i]){
            res += dfs(i-1, j-nums[i], memo, nums);
        }

        return memo[i][j] = res;
    }
}
