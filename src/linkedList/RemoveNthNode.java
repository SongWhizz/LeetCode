package linkedList;

public class RemoveNthNode {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode list = new ListNode(0, head);
        ListNode left = list;
        ListNode right = list;
        while (n-- > 0){
            right = right.next;
        }
        while (right.next != null){
            right = right.next;
            left = left.next;
        }
        left.next = left.next.next;
        return list.next;
    }

}
