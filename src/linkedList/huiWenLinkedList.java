package linkedList;

public class huiWenLinkedList {
    public boolean isPalindrome(ListNode head){
        ListNode mid = findMid(head);
        ListNode head2 = rev(mid);
        while (head2 != null){
            if (head.val != head2.val){
                return false;
            }
            head = head.next;
            head2 = head2.next;
        }
        return true;
    }

    private ListNode rev(ListNode head) {
        ListNode cur = head;
        ListNode rev = null;
        while (cur != null){
            ListNode next = cur.next;
            cur.next = rev;
            rev = cur;
            cur = next;
        }
        return rev;
    }

    private ListNode findMid(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null){
            fast = fast.next;
            slow = slow.next;
        }
        return slow;
    }


}
