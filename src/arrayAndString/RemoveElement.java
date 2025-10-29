package arrayAndString;

public class RemoveElement {
    public int removeElement(int[] nums, int val){
        int left = 0, right = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val){
                nums[left++] = nums[i];
            }
            right++;
        }
        return right;
    }
}
