package binarySearch;

public class MinimumSize {
    public int minimumSize(int[] nums, int maxOperations){
        int mx = 0;
        for (int num : nums) {
            mx = Math.max(mx, num);
        }

        int left = 0;
        int right = mx;
        while (left+1 < right){
            int mid = left + (right - left) / 2;
            if (Check(nums, maxOperations, mid)){
                right = mid;
            }else {
                left = mid;
            }
        }
        return right;
    }

    private boolean Check(int[] nums, int maxOperations, int m) {
        long cnt = 0;
        for (int num : nums) {
            cnt += (num-1)/m;
        }
        return cnt <= maxOperations;
    }
}
