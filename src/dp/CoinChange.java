package dp;

import java.util.Arrays;
import java.util.Map;

public class CoinChange {
    public int coinChange(int[] coins, int amount){
        int n = coins.length;
        int[][] f = new int[n+1][amount+1];
        Arrays.fill(f[0], Integer.MAX_VALUE / 2);
        f[0][0] = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= amount; j++) {
                if (j < coins[i]){
                    f[i+1][j] = f[i][j];
                }else {
                    f[i+1][j] = Math.min(f[i][j], f[i+1][j-coins[i]]+1);
                }
            }
        }
        int ans = f[n][amount];
        return ans < Integer.MAX_VALUE / 2 ? ans : -1;
    }

}
