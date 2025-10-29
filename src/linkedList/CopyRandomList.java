package linkedList;

public class CopyRandomList {
    public Node copyRandomList(Node head){
        if (head == null){
            return null;
        }

        for (Node cur = head; cur != null; cur = cur.next.next){
            Node temp = new Node(cur.val);
            temp.next = cur.next;
            cur.next = temp;
        }

        for (Node cur = head; cur != null; cur = cur.next.next){
            if (cur.random != null){
                cur.next.random = cur.random.next;
            }
        }

        Node newHead = head.next;
        Node cur = head;

        for (; cur.next.next != null; cur = cur.next){
            Node copy = cur.next;
            cur.next = copy.next;
            copy.next = copy.next.next;
        }

        cur.next = null;
        return newHead;
    }
}
