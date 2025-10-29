package binaryTree;

public class KthSmallest {
    private int ans;
    private int k;
    public int kthSmallest(TreeNode root, int k){
        this.k = k;
        return dfs(root);
    }

    private int dfs(TreeNode root) {
        if (root == null){
            return -1;
        }
        int res = dfs(root.left);
        if (res != -1){
            return res;
        }
        if (--k == 0){
            return root.val;
        }
        return dfs(root.right);
    }
}
