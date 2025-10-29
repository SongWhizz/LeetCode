package linkedList;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReorderList {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String a = in.nextLine();
        if (a.length() == 2){
            System.out.println("{}");
            return;
        }
        String b = a.substring(1, a.length()-1);
        String[] c = b.split(",");
        ListNode tmp = new ListNode(Integer.parseInt(c[0]));
        ListNode head = tmp;
        for (int i=1; i<c.length; i++){
            ListNode node = new ListNode(Integer.parseInt(c[i]));
            tmp.next = node;
            tmp = tmp.next;
        }
        reorderList(head);
    }

    private static void reorderList(ListNode head) {
        if (head == null){
            return;
        }
        List<ListNode> list = new ArrayList<>();
        while (head != null){
            list.add(head);
            head = head.next;
        }
        int i = 0;
        int j = list.size()-1;
        while (i<j){
            list.get(i++).next=list.get(j);
            if (i==j){
                break;
            }
            list.get(j--).next = list.get(i);
        }
        list.get(i).next = null;
    }
}
