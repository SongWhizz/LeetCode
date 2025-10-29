package skill;

public class NextPermutation {

    // 4,5,2,6,3,1
    // 3 2 1
    public void nextPermutation(int[] nums){

        int n = nums.length-1;
        while (n >= 1 && nums[n] <= nums[n-1]){
            n--;
        }

        if (n > 0){
            int pos = n - 1;
            for (int i = nums.length - 1; i>=n; i--){
                if (nums[i] > nums[pos]){
                    swap(nums, i, pos);
                    break;
                }
            }
        }

        // 4,5,3,6,2,1
        reverse(nums, n, nums.length-1);


    }

    private void reverse(int[] nums, int start, int end) {
        while (start < end){
            swap(nums, start, end);
            start++;
            end--;
        }
    }

    private void swap(int[] nums, int i, int pos) {
        int temp = nums[pos];
        nums[pos] = nums[i];
        nums[i] = temp;
    }
}
