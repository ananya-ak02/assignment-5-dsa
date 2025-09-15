class Q4 {
    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    static Node reverse(Node head) {
        Node prev = null, cur = head, nxt;
        while (cur != null) {
            nxt = cur.next;
            cur.next = prev;
            prev = cur;
            cur = nxt;
        }
        return prev;
    }

    static void print(Node head) {
        Node t = head;
        while (t != null) {
            System.out.print(t.data + " ");
            t = t.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        head.next = new Node(2);
        head.next.next = new Node(3);
        head.next.next.next = new Node(4);
        print(head);
        head = reverse(head);
        print(head);
    }
}

