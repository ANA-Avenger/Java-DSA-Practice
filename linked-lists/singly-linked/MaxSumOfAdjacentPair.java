public class MaxSumOfAdjacentPair {
    public ListNode reverse(ListNode head) {
        ListNode curr = head;
        ListNode prev = null, fwd = null;
        while (curr != null) {
            fwd = curr.next;
            curr.next = prev;
            prev = curr;
            curr = fwd;

        }
        return prev;
    }

    public int pairSum(ListNode head) {
        if (head == null)
            return 0;
        else if (head.next == null)
            return head.val;
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        int max = 0;
        ListNode head2 = slow.next;
        slow.next = null;
        head2 = reverse(head2);
        ListNode i = head;
        ListNode j = head2;
        while (i != null) {
            int sum = i.val + j.val;
            if (sum > max) {
                max = sum;
            }
            i = i.next;
            j = j.next;
        }
        return max;
    }
}
