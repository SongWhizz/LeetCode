package dp;

import java.util.Arrays;

public class Rob {

    public int rob(int[] nums){
        int n = nums.length;
        int[] memo = new int[n+1];
        Arrays.fill(memo, -1);
        return dfs(nums, memo, n);
    }

    private int dfs(int[] nums, int[] memo, int i) {
        if (i < 1){
            return 0;
        }

        if (memo[i] != -1){
            return memo[i];
        }

        int notChoose = dfs(nums, memo, i-1);
        int choose = dfs(nums, memo, i-2) + nums[i-1];
        return memo[i] = Math.max(notChoose, choose);
    }
}
