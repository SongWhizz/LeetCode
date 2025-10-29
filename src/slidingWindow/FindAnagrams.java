package slidingWindow;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FindAnagrams {
    public List<Integer> findAnagrams(String s, String p){
        List<Integer> ans = new ArrayList<>();
        char[] cntS = new char[26];
        char[] cntP = new char[26];
        for (char c : p.toCharArray()) {
            cntP[c-'a']++;
        }

        for (int r = 0; r < s.length(); r++) {
            cntS[s.charAt(r)-'a']++;
            int left = r+1-p.length();
            if (left<0){
                continue;
            }
            if (Arrays.equals(cntP, cntS)){
                ans.add(r);
            }
            cntS[s.charAt(left)-'a']--;
        }
        return ans;
    }
}
