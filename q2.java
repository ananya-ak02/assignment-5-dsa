class q2 {
    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    static Node deleteAll(Node head, int key) {
        int count = 0;
        Node t = head;
        while (t != null) {
            if (t.data == key) count++;
            t = t.next;
        }
        System.out.println("Count: " + count);
        while (head != null && head.data == key) head = head.next;
        Node cur = head;
        while (cur != null && cur.next != null) {
            if (cur.next.data == key) cur.next = cur.next.next;
            else cur = cur.next;
        }
        return head;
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
        head.next.next = new Node(1);
        head.next.next.next = new Node(2);
        head.next.next.next.next = new Node(1);
        head.next.next.next.next.next = new Node(3);
        head.next.next.next.next.next.next = new Node(1);
        head = deleteAll(head, 1);
        print(head);
    }
}

