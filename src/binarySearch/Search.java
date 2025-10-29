package binarySearch;

public class Search {
    public int search(int[] nums, int target){
        int left = 0;
        int right = nums.length-1;
        while (left <= right){
            int mid = left + (right-left)/2;
            if (nums[mid] >= target){
                right = mid-1;
            }else {
                left = mid + 1;
            }
        }
        if (left >= nums.length || nums[left] !=  target){
            return -1;
        }else {
            return left;
        }
        // 1 3 7 12
    }
}
