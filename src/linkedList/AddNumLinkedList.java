package linkedList;

import com.sun.org.apache.bcel.internal.generic.ARETURN;

public class AddNumLinkedList {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode list = new ListNode();
        ListNode cur = list;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0){
            if (l1 != null){
                carry += l1.val;
                l1 = l1.next;
            }
            if (l2 != null){
                carry += l2.val;
                l2 = l2.next;
            }
            cur.next = new ListNode(carry%10);

            carry /= 10;
        }
        return list.next;
    }
}
