
class Solution {
    public ListNode oddEvenList(ListNode head) {

        if (head == null) {
            return null;
        }

        ListNode oddDummy = new ListNode(-1);
        ListNode evenDummy = new ListNode(-1);

        ListNode odd = oddDummy;
        ListNode even = evenDummy;

        int index = 1;

        while (head != null) {

            ListNode next = head.next;
            head.next = null;

            if (index % 2 == 1) {
                odd.next = head;
                odd = odd.next;
            } else {
                even.next = head;
                even = even.next;
            }

            index++;
            head = next;
        }

        odd.next = evenDummy.next;

        return oddDummy.next;
    }
}
