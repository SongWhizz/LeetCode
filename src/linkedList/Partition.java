package linkedList;


public class Partition {
    public ListNode partition(ListNode head, int x){
        ListNode smallList = new ListNode(0);
        ListNode curSmall = smallList;
        ListNode bigList = new ListNode(0);
        ListNode curBig = bigList;
        while (head != null){
            if (head.val < x){
                curSmall.next = head;
                curSmall = curSmall.next;
            }else {
                curBig.next = head;
                curBig = curBig.next;
            }
            head = head.next;
        }
        curBig.next = null;
        curSmall.next = bigList.next;
        return smallList.next;
    }
}
