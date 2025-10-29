package slidingWindow;

public class LengthOfLongestSubstring {
    public int lengthOfLongestSubstring(String s){
        char[] c = s.toCharArray();
        int[] cnt = new int[128];
        int ans = 0;
        int left = 0;
        for (int right = 0; right < c.length; right++) {
            char temp = c[right];
            cnt[temp]++;
            while (cnt[temp]>1){
                cnt[c[left]]--;
                left++;
            }
            ans = Math.max(ans, right-left+1);
        }
        return ans;
    }
}
