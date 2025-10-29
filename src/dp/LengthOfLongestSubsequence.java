package dp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class LengthOfLongestSubsequence {
    public int lengthOfLongestSubsequence(List<Integer> nums, int target){
        Integer[] arr = nums.toArray(Integer[]::new);
        int n = arr.length;
        int[][] memo = new int[n][target+1];
        for (int[] a : memo) {
            Arrays.fill(a, -1);
        }
        int ans = dfs(n-1, target, arr, memo);
        return ans > 0 ? ans : -1;
    }

    private int dfs(int i, int j, Integer[] arr, int[][] memo) {
        if (i < 0){
            return j == 0 ? 0 : Integer.MIN_VALUE;
        }

        if (memo[i][j] != -1){
            return memo[i][j];
        }

        int res = dfs(i-1, j, arr, memo); //不选
        if (j >= arr[i]){
            res = Math.max(res, dfs(i-1, j-arr[i], arr, memo)+1);
        }
        return memo[i][j] = res;
    }

}
