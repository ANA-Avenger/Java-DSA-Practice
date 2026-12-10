public class Intersection {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode t1 = headA;
        ListNode t2 = headB;
        int len1 = 0, len2 = 0;
        while (t1 != null) {
            t1 = t1.next;
            len1++;
        }
        while (t2 != null) {
            t2 = t2.next;
            len2++;
        }

        t1 = headA;
        t2 = headB;
        if (len1 == len2) {
            while (t1 != t2) {
                t1 = t1.next;
                t2 = t2.next;

            }
            return t1;
        }
        if (len2 > len1) {
            int len = len2 - len1;
            for (int i = 0; i < len; i++) {
                t2 = t2.next;
            }
            while (t1 != t2) {
                t1 = t1.next;
                t2 = t2.next;

            }
            return t1;

        } else {
            int len = len1 - len2;
            for (int i = 0; i < len; i++) {
                t1 = t1.next;
            }
            while (t1 != t2) {
                t1 = t1.next;
                t2 = t2.next;

            }
            return t2;
        }

    }
}
