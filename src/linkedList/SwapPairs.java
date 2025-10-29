package linkedList;

public class SwapPairs {

    public ListNode swapPairs(ListNode head){
        ListNode list = new ListNode(0, head);
        ListNode temp = list;
        while (temp.next != null && temp.next.next != null){
            ListNode node1 = temp.next;
            ListNode node2 = temp.next.next;
            node1.next = node2.next;
            node2.next = node1;
            temp.next = node2;
            temp = node1;
        }
        return list.next;
    }
}
