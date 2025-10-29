package dp;

import java.util.Arrays;

public class LengthOfLIS {

//    public int lengthOfLIS(int[] nums){
//        int n = nums.length;
//        int[] memo = new int[n];
//        int ans = 0;
//        for (int i = 0; i < n; i++) {
//            ans = Math.max(ans, dfs(nums, memo, i));
//        }
//        return ans;
//    }
//
//    private int dfs(int[] nums, int[] memo, int i) {
//        if (memo[i] > 0){
//            return memo[i];
//        }
//
//        int res = 0;
//        for (int j = 0; j < nums.length; j++) {
//            if (nums[j] < nums[i]){
//                res = Math.max(res, dfs(nums, memo, j));
//            }
//        }
//        res++;
//        return memo[i] = res;
//    }

    public int lengthOfLIS(int[] nums){
        if (nums.length == 0){
            return 0;
        }
        int n = nums.length;
        int[] f = new int[n];
        f[0] = 1;
        int ans = 1;
        for (int i = 1; i < n; i++) {
            f[i] = 1;
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]){
                    f[i] = Math.max(f[i], f[j]+1);
                }
            }
            ans = Math.max(ans, f[i]);
        }
        return ans;
    }
}
