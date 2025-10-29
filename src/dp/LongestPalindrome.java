package dp;

public class LongestPalindrome {
    public String longestPalindrome(String s){
        int n = s.length();
        boolean[][] dp = new boolean[n][n];

        int maxLen = 1;
        int maxStart = 0;
        int maxEnd = 0;

        for (int r = 1; r < n; r++) {
            for (int l = 0; l < n; l++) {
                if (s.charAt(l)== s.charAt(r) && (r-l<=2 || dp[l+1][r-1])){
                    dp[l][r] = true;
                    if (r-l+1 > maxLen){
                        maxLen = r-l+1;
                        maxStart = l;
                        maxEnd = r;
                    }
                }
            }
        }
        return s.substring(maxStart, maxEnd+1);
    }
}
