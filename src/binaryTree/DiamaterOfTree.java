package binaryTree;

public class DiamaterOfTree {

    private int ans;
    public int diameterOfBinaryTree(TreeNode root){
        dfs(root);
        return ans;
    }

    private int dfs(TreeNode node) {
        if (node == null){
            return -1;
        }

        int llen = dfs(node.left) + 1;
        int rlen = dfs(node.right) + 1;
        ans = Math.max(ans, llen + rlen );
        return Math.max(llen, rlen);
    }


}
