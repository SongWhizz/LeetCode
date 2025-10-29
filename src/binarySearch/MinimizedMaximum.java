package binarySearch;

public class MinimizedMaximum {
    // 最小化最大值
    public int minimizedMaximum(int n, int[] quantities){
        int mx = 0;
        for (int quantity : quantities) {
            mx = Math.max(mx, quantity);
        }

        int left = 0;
        int right = mx;
        while (left+1 < right){
            int mid = left + (right - left) / 2;
            if (Check(mid, n, quantities)){
                right = mid;
            }else{
                left = mid;
            }
        }
        return right;
    }

    private boolean Check(int mx, int n, int[] quantities) {
        int cnt = 0;
        for (int q : quantities) {
            cnt += (q + mx - 1) / mx;
        }
        return cnt <= n;
    }
    // 0 11
    // 0 4
    // 3 4
    // 3 2
}
