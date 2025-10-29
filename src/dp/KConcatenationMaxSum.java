package dp;

public class KConcatenationMaxSum {
    public int kContatenationMaxSum(int[] arr, int k){
        if (k==1){
            return maxSubArray(arr, 1);
        }
        long ans = maxSubArray(arr, 2);
        int s = 0;
        for (int x : arr) {
            s += x;
        }
        ans += (long) Math.max(s, 0) * (k-2);
        return (int) (ans % 1_000_000_007);
    }

    private int maxSubArray(int[] arr, int repeat) {
        int n = arr.length;
        int ans = 0;
        int f = 0;
        for (int i = 0; i < n * repeat; i++) {
            f = Math.max(0, f) + arr[i];
            ans = Math.max(ans, f);
        }
        return ans;
    }
}
