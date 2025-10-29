package greedy;

import java.util.Arrays;

public class MinDeletion {

    public int minDeletion(String s, int k){
        int charNum = 0;
        int[] letters = new int[26];
        char[] S = s.toCharArray();
        for (char c : S) {
            if (letters[c - 'a'] == 0){
                letters[c - 'a']++;
                charNum++;
            }else {
                letters[c - 'a']++;
            }
        }
        if (charNum <= k){
            return 0;
        }

        Arrays.sort(letters);
        int res = 0;
        for (int i = 0; i < 26-k; i++) {
            res += letters[i];
        }
        return res;
    }
}
