package binaryTree;

public class SumNumbers {
    private int ans;
    public int sumNumbers(TreeNode root){
        dfs(root, 0);
        return ans;
    }

    private void dfs(TreeNode node, int num) {
        if (node == null){
            return;
        }

        num = num*10 + node.val;
        if (node.left == null && node.right == null){
            ans += num;
            return;
        }
        dfs(node.left, num);
        dfs(node.right, num);
    }
}
