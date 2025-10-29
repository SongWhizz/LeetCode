package arrayAndString;

public class RemoveDuplicates {
    public int removeDuplicates(int[] nums){
        int stackSize = 2;
        for (int i = 2; i < nums.length; i++) {
            if (nums[i] != nums[stackSize-2]){
                nums[stackSize++] = nums[i];
            }
        }
        return Math.min(stackSize, nums.length);
    }
}
