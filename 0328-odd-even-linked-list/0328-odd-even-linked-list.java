
import java.util.*;

class Solution {
    public ListNode oddEvenList(ListNode head) {

        if (head == null) {
            return null;
        }

        ArrayList<Integer> odd = new ArrayList<>();
        ArrayList<Integer> even = new ArrayList<>();

        int index = 1;
        ListNode temp = head;

        while (temp != null) {

            if (index % 2 == 1) {
                odd.add(temp.val);
            } else {
                even.add(temp.val);
            }

            index++;
            temp = temp.next;
        }

        ListNode dummy = new ListNode(-1);
        ListNode curr = dummy;

        for (int val : odd) {
            curr.next = new ListNode(val);
            curr = curr.next;
        }

        for (int val : even) {
            curr.next = new ListNode(val);
            curr = curr.next;
        }

        return dummy.next;
    }
}
