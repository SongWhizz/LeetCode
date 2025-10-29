package prefix;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class SubArraySum {
    public int subarraySum(int[] nums, int k){
        int n = nums.length;
        int[] sum = new int[n+1];
        Arrays.fill(sum, 0);
        for (int i = 0; i < nums.length; i++) {
            sum[i+1] = sum[i] + nums[i];
        }

        int ans = 0;
        Map<Integer, Integer> cnt = new HashMap<>(n+1, 1);
        for (int num : sum) {
            ans += cnt.getOrDefault(num-k, 0);
            cnt.merge(num, 1, Integer::sum);
        }

        return ans;
    }
}
