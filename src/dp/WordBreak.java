package dp;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class WordBreak {

//    public boolean wordBreak(String s, List<String> wordDict){
//        int maxLen = 0;
//        for (String word : wordDict) {
//            maxLen = Math.max(maxLen, word.length());
//        }
//
//        Set<String> words = new HashSet<>(wordDict);
//
//        int n = s.length();
//        int[] memo = new int[n];
//        Arrays.fill(memo, -1);
//        return dfs(s, words, memo, n, maxLen) == 1;
//    }
//
//    private int dfs(String s, Set<String> words, int[] memo, int i, int maxLen) {
//        if (i == 0){
//            return 1;
//        }
//
//        if (memo[i] != -1){
//            return memo[i];
//        }
//
//        for (int j = i-1; j >= Math.max(i-maxLen, 0); j--){
//            if (words.contains(s.substring(j,i)) && dfs(s, words, memo, j, maxLen) == 1){
//                return memo[i] = 1;
//            }
//        }
//        return memo[i] = 0;
//    }

    public boolean wordBreak(String s, List<String> wordDict){
        int n = s.length();
        boolean[] f=  new boolean[n+1];
        int maxLen = 0;
        for (String word : wordDict) {
            maxLen = Math.max(maxLen, word.length());
        }

        Set<String> words = new HashSet<>(wordDict);
        f[0] = true;
        for (int i = 1; i <= s.length(); i++) {
            for (int j = i-1; j >= Math.max(i-maxLen, 0); j--) {
                if (f[j] && words.contains(s.substring(j,i))){
                    f[i] = true;
                    break;
                }
            }
        }
        return f[n];
    }
}
