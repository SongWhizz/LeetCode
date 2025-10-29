package binaryTree;

import java.util.ArrayList;
import java.util.List;

public class BSTIterator {
    private int idx;
    private List<Integer> arr;

    public BSTIterator(TreeNode root){
        idx = 0;
        arr = new ArrayList<>();
        inorderTraversal(root, arr);
    }

    private void inorderTraversal(TreeNode root, List<Integer> arr) {
        if (root == null){
            return;
        }

        inorderTraversal(root.left, arr);
        arr.add(root.val);
        inorderTraversal(root.right, arr);
    }

    public int next(){
        return arr.get(idx++);
    }

    public boolean hasNext(){
        return idx < arr.size();
    }
}
