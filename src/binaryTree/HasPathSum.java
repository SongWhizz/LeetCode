package binaryTree;

public class HasPathSum {
    public boolean hasPathSum(TreeNode root, int targetSum){
        return dfs(root, targetSum);
    }

    private boolean dfs(TreeNode node, int targetSum) {
        if (node == null){
            return false;
        }
        if (node.left == null && node.right == null){
            return targetSum-node.val == 0;
        }
        boolean left = dfs(node.left, targetSum-node.val);
        boolean right = dfs(node.right, targetSum- node.val);
        return left || right;
    }
}
