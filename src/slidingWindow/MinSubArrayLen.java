package slidingWindow;

import java.util.Map;

public class MinSubArrayLen {
    public int minSubArrayLen(int target, int[] nums){
        int ans = nums.length+1;
        int left = 0;
        int sum = 0;
        for (int right = 0; right < nums.length; right++) {
            sum += nums[right];
            while (sum >= target){
                ans = Math.min(ans, right-left+1);
                sum -= nums[left++];
            }
        }
        return ans <= nums.length ? ans : 0;
    }
}
