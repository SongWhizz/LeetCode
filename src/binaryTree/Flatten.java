package binaryTree;

public class Flatten {
    private TreeNode head;
    public void flatten(TreeNode root){
        if (root == null){
            return;
        }

        flatten(root.right);
        flatten(root.left);

        root.right = head;
        root.left = null;
        head = root;
    }

//    private TreeNode dfs(TreeNode root) {
//        if (root == null){
//            return null;
//        }
//        TreeNode leftTail = dfs(root.left);
//        TreeNode rightTail = dfs(root.right);
//        if(leftTail != null){
//            leftTail.right = root.right;
//            root.right = root.left;
//            root.left = null;
//        }
//        return rightTail != null ? rightTail : leftTail != null ? leftTail : root;
//    }
}
