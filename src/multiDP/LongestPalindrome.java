package multiDP;

public class LongestPalindrome {

    public String longestPalindrome(String s){

//        if (s == null || s.length() < 2){
////            return s;
////        }
////
////        int strLen = s.length();
////        int maxStart = 0;
//        int maxEnd = 0;
//        int maxLen = 1;
//
//        boolean[][] dp = new boolean[strLen][strLen];
//
//        for (int r = 1; r < strLen; r++) {
//            for (int l = 0; l < r; l++) {
//                if (s.charAt(l) == s.charAt(r) && (r-l <= 2 || dp[l+1][r-1])){
//                    dp[l][r] = true;
//                    if (r-l+1 > maxLen){
//                        maxLen = r-l+1;
//                    }
//                    maxStart = l;
//                    maxEnd = r;
//                }
//            }
//        }
//
//        return s.substring(maxStart, maxEnd+1);

        if(s == null || s.length() < 2){
            return s;
        }

        int strLen = s.length();
        int left = 0;
        int right = 0;
        int len = 1;
        int maxLen = 1;
        int maxStart = 0;
        int maxEnd = 0;

        for (int i = 0; i < strLen; i++) {
            left = i-1;
            right = i+1;
            while (left>=0 && s.charAt(left) == s.charAt(i)){
                left--;
                len++;
            }

            while (right < strLen && s.charAt(i) == s.charAt(right)){
                right++;
                len++;
            }

            while (left>=0 && right<strLen && s.charAt(left) == s.charAt(right)){
                left--;
                right++;
                len += 2;
            }

            if (len > maxLen){
                maxLen = len;
                maxStart = left;
            }
            len=1;
        }
        return s.substring(maxStart+1, maxStart+maxLen+1);

    }
}
