package dp;

public class MaxSubArray {
    public int maxSubArray(int[] nums){
//        int n = nums.length;
//        int[] f = new int[n];
//        f[0] = nums[0];
//        int ans = f[0];
//        for (int i = 1; i < n; i++) {
//            f[i] = Math.max(f[i-1], 0) + nums[i];
//            ans = Math.max(ans, f[i]);
//        }
//        return ans;

        int ans = Integer.MIN_VALUE;
        int f = 0;
        for (int num : nums) {
            f = Math.max(f, 0) + num;
            ans = Math.max(ans, f);
        }
        return ans;
    }
}
