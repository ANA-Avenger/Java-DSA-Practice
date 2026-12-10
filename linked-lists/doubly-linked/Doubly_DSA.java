class ListNode {
    int val;
    ListNode next;
    ListNode prev;

    ListNode(int val) {
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}

class DLL {
    ListNode head;
    ListNode tail;
    int size = 0;

    void AddAtHead(int val) {
        ListNode temp = new ListNode(val);

        if (head == null)
            head = tail = temp;
        else {
            temp.next = head;
            head.prev = temp;
            head = temp;
        }
        size++;
    }

    void AddAtTail(int val) {
        ListNode temp = new ListNode(val);
        if (head == null)
            head = tail = temp;
        tail.next = temp;
        temp.prev = tail;
        temp = tail;
        size++;
    }

    void DeleteAtHead() {

        if (head == null)
            return;
        else {
            head = head.next;
            head.prev = null;
            size--;
        }
    }

    void DeleteAtTail() {

        if (head == null)
            return;
        else {
            tail = tail.prev;
            tail.next = null;
            size--;
        }
    }

    void Display() {
        ListNode temp = head;
        while (temp != null) {
            System.out.println(temp.val);
            temp = temp.next;
        }
    }

    void DisplayReverse() {
        ListNode temp = tail;
        while (temp != null) {
            System.out.println(temp.val);
            temp = temp.prev;
        }
    }

    void InsertAtIdx(int idx, int val) {
        if (idx < 0 || idx > size) {
            System.out.println("Invalid index");
            return;
        }

        if (idx == 0) {
            AddAtHead(val);
            return;
        }

        if (idx == size) {
            AddAtTail(val);
            return;
        }
        ListNode temp = new ListNode(val);
        ListNode slow = head;
        for (int i = 1; i < idx ; i++) {
            slow = slow.next;
        }
        ListNode fast = slow.next;
        slow.next = temp;
        temp.next = fast;
        fast.prev = temp;
        temp.prev = slow;
        size++;
    }
}

public class Doubly_DSA {
    public static void main(String[] args) {
        DLL list = new DLL();
        list.AddAtHead(100);
        list.AddAtHead(90);
        list.AddAtHead(80);
        list.AddAtHead(70);
        list.AddAtHead(60);
        list.AddAtHead(50);
        list.AddAtHead(40);
        list.AddAtHead(30);
        list.AddAtHead(20);
        list.AddAtHead(10);
        
        // list.Display();
        // list.DisplayReverse();
        // list.DeleteAtHead();
        // list.DeleteAtTail();
        // list.Display();
        list.InsertAtIdx(2, 69);
        list.Display();
    }
}
