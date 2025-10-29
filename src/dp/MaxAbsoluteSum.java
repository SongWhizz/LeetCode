package dp;

public class MaxAbsoluteSum {
    public int maxAbsoluteSum(int[] nums){
        int ans = 0, fMax = 0, fMin = 0;
        for (int x : nums) {
            fMax = Math.max(0, fMax) + x;
            fMin = Math.min(0, fMin) + x;
            ans = Math.max(ans, Math.max(fMax, fMin));
        }
        return ans;
    }
}
