package binaryTree;

public class ValidBST {

    public boolean isValidBST(TreeNode root){
        return valid(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean valid(TreeNode node, long minValue, long maxValue) {
        if (node == null){
            return true;
        }
        long val = node.val;

        return minValue < val && val < maxValue &&valid(node.left, minValue, node.val) && valid(node.right, node.val, maxValue);
    }
}
