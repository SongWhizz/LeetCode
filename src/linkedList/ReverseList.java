package linkedList;

public class ReverseList {
    public ListNode reverseList(ListNode head){
        ListNode cur = head;
        ListNode next = null;
        ListNode res = null;
        while (cur != null){
            next = cur.next;
            cur.next = res;
            res = cur;
            cur = next;
        }
        return res;
    }
}
