package subString;

import java.util.HashMap;
import java.util.Map;

public class SubarraySum {
    public int subarraySum(int[] nums, int k){
        int n = nums.length;
        int[] sum = new int[n+1];
        for (int i = 0; i < nums.length; i++) {
            sum[i+1] = sum[i] + nums[i];
        }

        int ans = 0;
        Map<Integer, Integer> map = new HashMap<>();
        for (int num : sum) {
            ans += map.getOrDefault(num-k, 0);
            map.merge(num, 1, Integer::sum);
        }
        return ans;
    }
}
