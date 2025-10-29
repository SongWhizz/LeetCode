package linkedList;

public class IsPalindrome {
    public boolean isPalindrome(ListNode head){
        ListNode mid = findMid(head);
        ListNode head2 = rev(mid);
        while (head2 != null){
            if (head.val != head2.val){
                return false;
            }
            head2 = head2.next;
            head = head.next;
        }
        return true;
    }

    private ListNode rev(ListNode head) {
        ListNode cur = head;
        ListNode revList = null;
        while (cur != null){
            ListNode next = cur.next;
            cur.next = revList;
            revList = cur;
            cur = next;
        }
        return revList;
    }

    private ListNode findMid(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null || fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}
