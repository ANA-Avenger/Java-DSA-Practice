public class partition_list {
    public ListNode partition(ListNode head, int x) {
        ListNode t1 = new ListNode(-1);
        t1.next = head;
        ListNode t2 = new ListNode(-1);
        t2.next = head;
        ListNode d1 = t1;
        ListNode d2 = t2;
        ListNode temp = head;
        
        while (temp != null) {
            if (temp.val < x) {
                t1.next = temp;
                t1 = t1.next;

            } else if (temp.val >= x) {
                t2.next = temp;
                t2 = t2.next;
            }
            temp = temp.next;

        }
        t1.next = null;
        t2.next = null;
        
        t1.next = d2.next;
        return d1.next;
    }
}
