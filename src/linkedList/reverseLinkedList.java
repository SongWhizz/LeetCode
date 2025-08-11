package linkedList;

public class reverseLinkedList {

    public ListNode reverseList(ListNode head){
        ListNode rev = null;
        ListNode current = head;
        while (current != null){
            ListNode next = current.next;
            current.next = rev;
            rev = current;
            current = current.next;
        }
        return rev;
    }
}
