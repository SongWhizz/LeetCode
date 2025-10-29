package binaryTree;

public class KthSmallestVal {
    private int ans;
    private int k;

    public int kthSmallest(TreeNode root, int k){
        this.k = k;
        dfs(root);
        return ans;
    }

    /*private void dfs(TreeNode node) {
        if (k ==0 || node == null){
            return;
        }
        dfs(node.left);
        if (--k == 0){
            ans = node.val;
        }
        dfs(node.right);
    }*/

    private int dfs(TreeNode node) {
        if (node == null){
            return -1;
        }
        int res = dfs(node.left);
        if (res != -1){
            return res;
        }

        if (--k == 0){
            return node.val;
        }
        return dfs(node.right);
    }
}
