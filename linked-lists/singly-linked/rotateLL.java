public class rotateLL {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode t = head;
        int length = 0;
        while (t != null) {
            t = t.next;
            length++;
        }
        k = k % length;

        if (k == 0) {
            return head;
        }

        ListNode fast = head;
        ListNode slow = head;
        for (int i = 0; i <= k; i++) {
            fast = fast.next;
        }

        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        ListNode a = slow.next;
        slow.next = null;
        ListNode temp = a;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = head;
        return a;
    }
}
