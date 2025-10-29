package ordinaryArray;

public class MaxSubArray {
    public int maxSubArray(int[] nums){
        int ans = Integer.MIN_VALUE;
        int minPreSum = 0;
        int f = 0;
        for (int num : nums) {
            f += num;
            ans = Math.max(ans, f-minPreSum);
            minPreSum = Math.min(minPreSum, f);
        }
        return ans;
    }
}
