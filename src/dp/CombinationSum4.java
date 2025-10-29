package dp;

import java.util.Arrays;

public class CombinationSum4 {
    public int combinationSum4(int[] nums, int target) {
        int[] memo = new int[target+1];
        Arrays.fill(memo,-1);
        return dfs(target, nums, memo);
    }

    private int dfs(int i, int[] nums, int[] memo) {
        if (i == 0){
            return 1;
        }
        if (memo[i] != -1){
            return memo[i];
        }
        int res = 0;
        for (int num : nums) {
            if (num <= i){
                res += dfs(i-num, nums, memo);
            }
        }
        return memo[i] = res;
    }
//    public int conbinationSum4(int[] nums, int target){
//        int[] f = new int[target+1];
//        f[0] = 1;
//        for (int i = 1; i < target; i++) {
//            for (int x : nums) {
//                if (x <= i){
//                    f[i] += f[i-x];
//                }
//            }
//        }
//        return f[target];
//    }

}
