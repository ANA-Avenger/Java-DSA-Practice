import java.util.*;
// class Node{
//     int val;
//     Node next;
//     Node(int val){
//         this.val = val;
//     }
// }
public class DisplayList {
    public static void display(Node head) {
        // Node temp = head;
        // while (temp != null) {
        // System.out.print(temp.val + " ");
        // temp = temp.next;
        // }
        for (Node temp = head; temp != null; temp = temp.next) {
            System.out.print(temp.val+" ");
        }
        System.out.println();
    }
    public static void displayRec(Node head){
        if(head == null) return;
        System.out.println(head.val);
        displayRec(head.next);
    }
    public static int get(Node head, int idx){
        Node temp = head;
        for (int i = 0; i < idx ; i++) {
            temp = temp.next;
        }
        return temp.val;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Node a = new Node(sc.nextInt());
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(50);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        sc.close();
        displayRec(a);
    }
}
