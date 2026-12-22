class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) return head;
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode before = dummy;
        for (int i = 1; i < left; i++) before = before.next;
        ListNode current = before.next;
        for (int i = 0; i < right - left; i++) {
            ListNode node = current.next;
            current.next = node.next;
            node.next = before.next;
            before.next = node;
        }
        return dummy.next;
    }
}
