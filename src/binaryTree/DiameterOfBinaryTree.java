package binaryTree;

public class DiameterOfBinaryTree {
    private int ans;
    public int diameterOfBinaryTree(TreeNode root){
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode root) {
        if (root == null){
            return -1;
        }

        int lLen = dfs(root.left) + 1;
        int rLen = dfs(root.right) + 1;
        ans = Math.max(ans, lLen+rLen);
        return Math.max(lLen, rLen);
    }
}
