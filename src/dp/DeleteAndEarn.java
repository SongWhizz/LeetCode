package dp;

public class DeleteAndEarn {
    public int deleteAndEarn(int[] nums){
        int mx = 0;
        for (int num : nums) {
            mx = Math.max(num, mx);
        }

        int[] arr = new int[mx+1];
        for (int num : nums) {
            arr[num] += num;
        }
        int ans = dp(arr);
        return ans;
    }

    private int dp(int[] arr) {
        int f0 = 0;
        int f1 = 0;
        for (int num : arr) {
            int newf = Math.max(f1, f0+num);
            f0 = f1;
            f1 = newf;
        }
        return f1;
    }
}
