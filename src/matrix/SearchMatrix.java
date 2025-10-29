package matrix;

public class SearchMatrix {
    public boolean searchMatrix(int[][] matrix, int target){
        for (int[] row : matrix) {
            int res = search(row, target);
            if (res >= 0){
                return true;
            }
        }
        return false;
    }

    private int search(int[] nums, int target) {
        int left = 0, right = nums.length-1;
        while (left <= right){
            int mid = (right - left)/2 + left;
            int num = nums[mid];
            if (num == target){
                return mid;
            } else if (num > target) {
                right = mid - 1;
            }else {
                left = left + 1;
            }
        }
        return -1;
    }
}
