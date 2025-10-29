package binaryTree;

import java.util.ArrayList;
import java.util.List;

public class Connect {
    private final List<Node> pre = new ArrayList<>();
    public Node connect(Node root){
        dfs(root, 0);
        return root;
    }

    private void dfs(Node node, int depth) {
        if (node == null){
            return;
        }
        if (depth == pre.size()){
            pre.add(node);
        }else {
            pre.get(depth).next = node;
            pre.set(depth, node);
        }
        dfs(node.left, depth+1);
        dfs(node.right, depth+1);
    }
}
