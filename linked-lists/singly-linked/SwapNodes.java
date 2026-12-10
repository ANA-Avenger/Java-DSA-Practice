class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class SwapNodes {
    public ListNode swapNodes(ListNode head, int k) {
        
        ListNode fast = head;
        ListNode slow = head;
        for (int i = 1; i <= k; i++) {
            fast = fast.next;

        }
        while (fast != null) {
            fast = fast.next;
            slow = slow.next;
        }
        fast = head;
        for (int i = 1; i <= k - 1; i++) {
            fast = fast.next;

        }
        int temp = slow.val;
        slow.val = fast.val;
        fast.val = temp;
        return head;

    }
}
