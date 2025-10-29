package linkedList;

public class RotateRight {
    public ListNode rotateRight(ListNode head, int k){
        ListNode dummy = new ListNode(0, head);
        ListNode left = dummy, right = dummy;

        while (k-- > 0){
            right = right.next;
            if (right.next == null){
                right = dummy.next;
            }
        }

        while (right.next != null){
            left = left.next;
            right = right.next;
        }

        right.next = dummy.next;
        dummy.next = left.next;
        left.next = null;
        return dummy.next;
    }
}
