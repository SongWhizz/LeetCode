package ordinaryArray;

public class Rotate {
    public void rotate(int[] nums, int k){
        int n = nums.length;
        k %= n;
        myReverse(nums, 0, n-1);
        myReverse(nums, 0, k-1);
        myReverse(nums, k, n-1);
    }

    private void myReverse(int[] nums, int i, int j) {
        while (i<j){
            int temp = nums[i];
            nums[i++] = nums[j];
            nums[j--] = temp;
        }
    }
}
