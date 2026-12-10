import java.util.Scanner;

class Node {

    int val;
    Node next;

    Node(int val) {
        this.val = val;
    }

    Node() {

    }
}

class LinkedList {
    Node head, tail; // null
    int size = 0;

    int search(int val) {
        Node temp = head;
        int idx = 0;
        if (head == null)
            return -1;
        while (temp != null) {
            if (temp.val == val)
                return idx;
            temp = temp.next;
            idx++;
        }
        return -1;

    }

    void addTail(int a) {
        Node temp = new Node(a);

        if (head == null) {
            head = tail = temp;
        } else {
            tail.next = temp;
            tail = temp;
        }
        size++;
    }

    void addFront(int a) {
        Node temp = new Node(a);
        if (head == null) {
            head = tail = temp;
        } else {
            temp.next = head;
            head = temp;
        }
        size++;
    }

    void display() {
        if (head == null) {
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    void deleteHead() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
    }

    void insert(int idx, int val) {

        if (idx > size || idx < 0) {
            System.out.println("Index not present");
            return;
        }
        if (idx == size) {
            addTail(val);
        }
        if (idx == 0) {
            addFront(val);
        }
        Node temp = head;
        Node t = new Node(val);
        for (int i = 1; i < idx; i++) {
            temp = temp.next;
        }
        t.next = temp.next;
        temp.next = t;
        size++;
    }

    void deleteAtIdx(int idx) {
        if (idx >= size || idx < 0) {
            System.out.println("Error");
            return;
        }
        if (idx == 0) {
            deleteHead();
            return;
        }
        Node temp = head;
        for (int i = 0; i < idx-1; i++) {
            temp = temp.next;
        }
        if (idx == size - 1)
            tail = temp;
        temp.next = temp.next.next;
        size--;
    }
}

public class LinkedListDSA {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList ll = new LinkedList();
        ll.addTail(10);
        ll.addTail(20);
        ll.addTail(30);
        ll.addTail(40);
        ll.addTail(50);
        // ll.deleteHead();
        // ll.addFront(15);
        ll.display();
        // ll.insert(3, 45);
        ll.deleteAtIdx(3);
        ll.display();
        // System.out.println(ll.size);
        sc.close();
    }
}