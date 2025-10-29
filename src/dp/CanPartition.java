package dp;

import java.util.Arrays;

public class CanPartition {

    public boolean canPartition(int[] nums){
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        if (sum%2 != 0){
            return false;
        }
        int target = sum/2;
        int n = nums.length;
        int[][] memo = new int[n][target+1];
        for (int[] arr : memo) {
            Arrays.fill(arr, -1);
        }
        return dfs(n-1, nums, memo, target);
    }

    private boolean dfs(int i, int[] nums, int[][] memo, int target) {
        if (i<0){
            return target == 0;
        }

        if (memo[i][target] != -1){
            return memo[i][target] == 1;
        }

        boolean res;
        if (nums[i] > target){
            res = dfs(i-1, nums, memo, target);
        }else {
            res = dfs(i-1, nums, memo, target-nums[i]) || dfs(i-1, nums, memo, target);
        }
        memo[i][target] =  (res ? 1 : 0);
        return res;
    }
}
