package binaryTree;

public class CountNodes {
    private int ans;
    public int countNodes(TreeNode root){
        dfs(root);
        return ans;
    }

    private void dfs(TreeNode node) {
        if (node == null){
            return;
        }
        ans += 1;
        dfs(node.left);
        dfs(node.right);
    }
}
