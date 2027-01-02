class Solution {
    public ListNode frequenciesOfElements(ListNode head) {
        Map<Integer, Integer> count = new HashMap<>();
        for (ListNode cur = head; cur != null; cur = cur.next) count.merge(cur.val, 1, Integer::sum);
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int c : count.values()) {
            tail.next = new ListNode(c);
            tail = tail.next;
        }
        return dummy.next;
    }
}