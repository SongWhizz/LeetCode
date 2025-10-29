package binaryTree;

public class Tree2LinkedList {

//    private TreeNode head = null;
//    public void flatten(TreeNode root){
//        if (root == null){
//            return;
//        }
//        flatten(root.right);
//        flatten(root.left);
//        root.right = head;
//        root.left = null;
//        head = root;
//    }


    public void flatten(TreeNode root){
        dfs(root);
    }

    private TreeNode dfs(TreeNode root) {
        if (root == null){
            return null;
        }
        TreeNode leftTail = dfs(root.left);
        TreeNode rightTail = dfs(root.right);

        if (leftTail != null){
            leftTail.right = root.right;
            root.right = root.left;
            root.left = null;
        }
        if (rightTail != null){
            return rightTail;
        }else {
            if (leftTail != null){
                return leftTail;
            }else {
                return root;
            }
        }
    }
}
