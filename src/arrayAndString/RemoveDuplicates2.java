package arrayAndString;

public class RemoveDuplicates2 {
    public int removeDuplicates(int[] nums){
        int stackSize = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] != nums[stackSize-1]){
                nums[stackSize++] = nums[i];
            }
        }
        return stackSize;
    }
}
