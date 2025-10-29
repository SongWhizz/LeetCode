package dp;

import java.util.Arrays;

public class LongestCommonSubsequence {
    private char[] s1, s2;
    private int[][] memo;

    public int LongestCommonSubsequence(String text1, String text2){
        s1 = text1.toCharArray();
        s2 = text2.toCharArray();
        int m = s1.length;
        int n = s2.length;
        int[][] f = new int[m+1][n+1];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (s1[i] == s2[j]){
                    f[i+1][j+1] = f[i][j] + 1;
                }else {
                    f[i+1][j+1] = Math.max(f[i][j+1], f[i+1][j]);
                }
            }
        }
        return f[m][n];
    }


}
