package binaryTree;



public class SortedListToBST {
    public TreeNode sortedListToBST(ListNode head){
        if (head == null){
            return null;
        }else if (head.next == null){
            return new TreeNode(head.val);
        }else {
            return dfs(head);
        }
    }

    private TreeNode dfs(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        ListNode pre = null;
        while (fast != null && fast.next != null){
            pre = slow;
            slow = slow.next;
            fast = fast.next.next;
        }
        pre.next = null;

        TreeNode root = new TreeNode(slow.val);
        root.left = dfs(head);
        root.right = dfs(slow.next);
        return root;
    }
}
