package dp;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MaximumTotalDamage {
    public long maximumTotalDamage(int[] power){
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int num : power) {
            cnt.merge(num, 1, Integer::sum);
        }

        int n = cnt.size();
        int[] arr = new int[n];
        int index = 0;
        for (int key : cnt.keySet()) {
            arr[index++] = key;
        }
        Arrays.sort(arr);
        long[] memo = new long[n];
        Arrays.fill(memo, -1);
        return dp(arr, cnt, memo, n-1);
    }

    private long dp(int[] arr, Map<Integer, Integer> cnt, long[] memo, int i) {
        if (i<0){
            return -1;
        }
        if (memo[i] != -1){
            return memo[i];
        }

        int x = arr[i];
        int j = i;
        while (j>0 && arr[j-1] >= x-2){
            j--;
        }
        return memo[i] = Math.max(dp(arr, cnt, memo, i-1), dp(arr, cnt, memo, j-1) + (long) x * cnt.get(x));
    }
}
