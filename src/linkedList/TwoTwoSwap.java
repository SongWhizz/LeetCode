package linkedList;

public class TwoTwoSwap {
//    public ListNode swapPairs(ListNode head) {
//        ListNode cur = head;
//        while (cur != null){
//            ListNode next = cur.next;
//            cur.next = next.next;
//            next.next = cur;
//            cur = cur.next;
//        }
//        return head;
//    }

    public ListNode swapPairs(ListNode head) {
        ListNode list = new ListNode(0, head);
        ListNode node0 = list;
        ListNode node1 = head;

        while (node1 != null && node1.next != null){
            ListNode node2 = node1.next;
            ListNode node3 = node2.next;

            node0.next = node2;
            node2.next = node1;
            node1.next = node3;

            node0 = node1;
            node1 = node3;
        }
        return list;
    }
}
