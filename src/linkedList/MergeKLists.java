package linkedList;

import java.util.Comparator;
import java.util.PriorityQueue;

public class MergeKLists {
    public ListNode mergeKLists(ListNode[] lists){
        if (lists == null || lists.length == 0){
            return null;
        }
        PriorityQueue<ListNode> queue = new PriorityQueue<>(lists.length, new Comparator<ListNode>() {
            @Override
            public int compare(ListNode o1, ListNode o2) {
                if (o2.val > o1.val){
                    return -1;
                } else if (o2.val == o1.val) {
                    return 0;
                }else {
                    return 1;
                }
            }
        });

        ListNode dummy = new ListNode(0);
        ListNode p = dummy;
        for (ListNode list : lists) {
            if (list != null){
                queue.add(list);
            }
        }

        while (!queue.isEmpty()){
            p.next = queue.poll();
            p = p.next;
            if (p.next != null){
                queue.add(p.next);
            }
        }
        return dummy.next;
    }
}
