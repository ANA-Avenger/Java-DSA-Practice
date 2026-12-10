public class Sort_List {
    public ListNode sortList(ListNode head) {
        if (head==null || head.next == null)
            return head;
        ListNode temp = head;
        int length = 0;
        while (temp != null) {
            temp = temp.next;
            length++;
        }
        ListNode slow = head;
        ListNode fast = head;
        if (length % 2 == 0) {
            while (fast.next.next != null) {
                slow = slow.next;
                fast = fast.next;
            }
        } else {
            while (fast.next != null) {
                slow = slow.next;
                fast = fast.next.next;
            }
        }

        ListNode a = slow.next;
        slow.next = null;
        head = sortList(head);
        a = sortList(a);
        return mergeTwoLists(head, a);
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                temp.next = list1;
                list1 = list1.next;
            } else {
                temp.next = list2;
                list2 = list2.next;
            }
            temp = temp.next;
        }
        if (list1 != null) {
            temp.next = list1;
        } else {
            temp.next = list2;
        }
        return dummy.next;

    }
}
