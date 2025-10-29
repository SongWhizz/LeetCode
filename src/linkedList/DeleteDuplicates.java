package linkedList;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DeleteDuplicates {
    public ListNode deleteDuplicate(ListNode head){
        ListNode dummy = new ListNode(0, head);
        ListNode cur = dummy;
        while (cur.next != null && cur.next.next != null){
            int val = cur.next.val;
            if (cur.next.next.val == val){
                while (cur.next != null && cur.next.val == val){
                    cur.next = cur.next.next;
                }
            }else {
                cur = cur.next;
            }
        }
        return dummy.next;
    }
}
