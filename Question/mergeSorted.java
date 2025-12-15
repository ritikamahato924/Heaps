import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class mergeSorted {

    public static Node merge(Node lists[]) {

        PriorityQueue<Node> pq = new PriorityQueue<>((a, b) -> a.data - b.data);

        for (int i = 0; i < lists.length; i++) {
            if (lists[i] != null) {
                pq.add(lists[i]);
            }
        }

        Node dummy = new Node(-1);
        Node tail = dummy;

        while (!pq.isEmpty()) {
            Node curr = pq.poll();
            tail.next = curr;
            tail = tail.next;

            if (curr.next != null) {
                pq.add(curr.next);
            }
        }
        return dummy.next;
    }

    public static void print(Node head) {
        while (head != null) {
            System.out.print(head.data + " -> ");
            head = head.next;
        }
        System.out.print("NULL");
    }

    public static void main(String[] args) {
        // List 1: 1 -> 3 -> 7
        Node l1 = new Node(1);
        l1.next = new Node(3);
        l1.next.next = new Node(7);

        // List 2: 2 -> 4 -> 8
        Node l2 = new Node(2);
        l2.next = new Node(4);
        l2.next.next = new Node(8);

        // List 2: 9 -> 10 -> 11
        Node l3 = new Node(9);
        l3.next = new Node(10);
        l3.next.next = new Node(11);

        Node lists[] = { l1, l2, l3 };

        Node result = merge(lists);

       print(result);

    }
}
