package binaryTree;

import java.util.HashMap;
import java.util.Map;

public class BuildTree2 {
    Map<Integer, Integer> indexMap = new HashMap<>();
    public TreeNode buildTree(int[] inorder, int[] postorder){
        for (int i = 0; i < inorder.length; i++) {
            indexMap.put(inorder[i], i);
        }
        int n = inorder.length;
        return myBuildTree(inorder, postorder, 0, n-1, 0, n-1);
    }

    private TreeNode myBuildTree(int[] inorder, int[] postorder, int postorder_left, int postorder_right, int inorder_left, int inorder_right) {
        if (postorder_left > postorder_right){
            return null;
        }

        int root_index = postorder_right;
        int inorder_root = indexMap.get(postorder[root_index]);

        TreeNode root = new TreeNode(postorder[postorder_right]);
        int right_size = inorder_right - inorder_root;
        root.left = myBuildTree(inorder, postorder, postorder_left, postorder_right-right_size-1, inorder_left, inorder_root-1);
        root.right = myBuildTree(inorder, postorder, postorder_right-right_size, postorder_right-1, inorder_root+1, inorder_right);
        return root;
    }
}
