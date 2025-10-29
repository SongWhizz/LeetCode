package fenzhi;


public class SortedArrayToBST {
    public TreeNode sortedArrayToBST(int[] nums){
        return helper(nums, 0, nums.length-1);
    }

    private TreeNode helper(int[] nums, int left, int right) {
        if (left > right){
            return null;
        }

        int mid = (left + right) / 2;
        TreeNode root = new TreeNode(nums[mid]);
        TreeNode leftTree = helper(nums, left, mid-1);
        TreeNode rightTree = helper(nums, mid+1, right);
        return root;
    }
}
