package dp;

public class Rob2 {
    public int rob(int[] nums){
        int n = nums.length;
        return Math.max(rob1(nums, 2, n-1) + nums[0], rob1(nums, 1, n));
    }

    private int rob1(int[] nums, int start, int end) {
        int f0 = 0;
        int f1 = 0;
        for (int i = start; i < end; i++) {
            int newf = Math.max(f0 + nums[i], f1);
            f0 = f1;
            f1 = newf;
        }
        return f1;
    }
}
