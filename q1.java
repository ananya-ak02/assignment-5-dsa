import java.util.Scanner;

class Node {
    int data;
    Node next;
    Node(int d) { data = d; }
}

class SinglyLinkedList {
    Node head;

    void insertBeg(int x) {
        Node n = new Node(x);
        n.next = head;
        head = n;
    }

    void insertEnd(int x) {
        Node n = new Node(x);
        if (head == null) {
            head = n;
            return;
        }
        Node t = head;
        while (t.next != null) t = t.next;
        t.next = n;
    }

    void insertBefore(int val, int x) {
        if (head == null) return;
        if (head.data == val) {
            insertBeg(x);
            return;
        }
        Node t = head;
        while (t.next != null && t.next.data != val) t = t.next;
        if (t.next != null) {
            Node n = new Node(x);
            n.next = t.next;
            t.next = n;
        }
    }

    void insertAfter(int val, int x) {
        Node t = head;
        while (t != null && t.data != val) t = t.next;
        if (t != null) {
            Node n = new Node(x);
            n.next = t.next;
            t.next = n;
        }
    }

    void delBeg() {
        if (head != null) head = head.next;
    }

    void delEnd() {
        if (head == null) return;
        if (head.next == null) {
            head = null;
            return;
        }
        Node t = head;
        while (t.next.next != null) t = t.next;
        t.next = null;
    }

    void delNode(int val) {
        if (head == null) return;
        if (head.data == val) {
            head = head.next;
            return;
        }
        Node t = head;
        while (t.next != null && t.next.data != val) t = t.next;
        if (t.next != null) t.next = t.next.next;
    }

    void search(int val) {
        Node t = head;
        int pos = 1;
        while (t != null) {
            if (t.data == val) {
                System.out.println("Found at position " + pos);
                return;
            }
            t = t.next;
            pos++;
        }
        System.out.println("Not found");
    }

    void display() {
        Node t = head;
        while (t != null) {
            System.out.print(t.data + " ");
            t = t.next;
        }
        System.out.println();
    }
}

public class q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList l = new SinglyLinkedList();
        while (true) {
            System.out.println("1-InsertBeg 2-InsertEnd 3-InsertBefore 4-InsertAfter");
            System.out.println("5-DelBeg 6-DelEnd 7-DelNode 8-Search 9-Display 10-Exit");
            int ch = sc.nextInt();
            if (ch == 1) l.insertBeg(sc.nextInt());
            else if (ch == 2) l.insertEnd(sc.nextInt());
            else if (ch == 3) l.insertBefore(sc.nextInt(), sc.nextInt());
            else if (ch == 4) l.insertAfter(sc.nextInt(), sc.nextInt());
            else if (ch == 5) l.delBeg();
            else if (ch == 6) l.delEnd();
            else if (ch == 7) l.delNode(sc.nextInt());
            else if (ch == 8) l.search(sc.nextInt());
            else if (ch == 9) l.display();
            else break;
        }
        sc.close();
    }
}
