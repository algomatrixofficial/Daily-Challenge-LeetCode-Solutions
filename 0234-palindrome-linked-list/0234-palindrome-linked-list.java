
class Solution {

    public ListNode reverse(ListNode head) {
        ListNode prev = null;

        while (head != null) {
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }

        return prev;
    }

    public boolean isPalindrome(ListNode head) {

        if (head == null || head.next == null) {
            return true;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode secondHalf = reverse(slow);

        ListNode left = head;
        ListNode right = secondHalf;

        boolean result = true;

        while (right != null) {
            if (left.val != right.val) {
                result = false;
                break;
            }

            left = left.next;
            right = right.next;
        }

        reverse(secondHalf);

        return result;
    }
}
