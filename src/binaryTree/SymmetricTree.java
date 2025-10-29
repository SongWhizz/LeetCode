package binaryTree;

public class SymmetricTree {

    public boolean isSymmetric(TreeNode root){
        return isSame(root.left, root.right);
    }

    private boolean isSame(TreeNode left, TreeNode right) {
        if (left == null || right == null){
            return left == right;
        }
        return left.val == right.val && isSame(left.left, right.right) && isSame(left.right, right.left);
    }
}
