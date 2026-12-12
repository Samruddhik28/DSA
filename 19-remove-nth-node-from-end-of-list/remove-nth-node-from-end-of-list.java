class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if (head == null) {
            return null;
        }

        // Pass 1: Count total number of nodes in the list
        ListNode temp = head;
        int len = 0;
        while (temp != null) {
            len++;
            temp = temp.next;
        }

        // Edge Case: If n equals the length, we are deleting the head node
        if (len == n) {
            return head.next;
        }

        // Pass 2: Walk to the node right before the target (position len - n)
        temp = head;
        int count = 1;
        while (temp != null && count < len - n) {
            temp = temp.next;
            count++;
        }

        // Skip over the nth node from the end
        if (temp != null && temp.next != null) {
            temp.next = temp.next.next;
        }

        return head;
    }
}