package dp;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class CountGoodStrings {

    private static final int MOD = 1_000_000_007;
//    public int countGoodStrings(int low, int high, int zero, int one){\
//        int[] memo = new int[high+1];
//        Arrays.fill(memo, -1);
//        int ans = 0;
//        for (int i = low; i <= high; i++) {
//            ans = (ans + dfs(i, zero, one, memo)) % MOD;
//        }
//        return ans;
//    }
//
//    private int dfs(int i, int zero, int one, int[] memo) {
//        if (i < 0){
//            return 0;
//        }
//        if (i == 0){
//            return 1;
//        }
//
//        if (memo[i] != -1){
//            return memo[i];
//        }
//
//        return memo[i] = (dfs(i-zero, zero, one, memo) + dfs(i-one, zero, one, memo)) % MOD;
//    }



    public int countGoodStrings(int low, int high, int zero, int one){
        int[] memo = new int[high+1];
        Arrays.fill(memo, -1);
        int ans = 0;
        for (int i = low; i <= high; i++) {
            ans = (ans + dfs(i, zero, one, memo)) % MOD;
        }
        return ans;
    }

    private int dfs(int i, int zero, int one, int[] memo) {
        if (i < 0){
            return 0;
        }

        if (i == 0){
            return 1;
        }
        if (memo[i] != -1){
            return memo[i];
        }

        return memo[i] = (dfs(i-zero, zero, one, memo) + dfs(i-zero, zero, one, memo)) % MOD;
    }

}
