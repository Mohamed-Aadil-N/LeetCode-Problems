class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode front = head;
        ListNode back = head.next;
        ListNode pre = null, temp = null;

        // 1. Find the end of the first half
        while (back != null && back.next != null) {
            back = back.next.next;
            front = front.next;
        }

        // Move 'front' to the first node of the second half
        front = front.next;

        // 2. Reverse the entire second half
        while (front != null) {
            temp = front.next;
            front.next = pre;
            pre = front;
            front = temp;
        }

        // 3. Compare the first half (head) with the reversed second half (pre)
        while (pre != null) {
            if (head.val != pre.val) {
                return false;
            }
            head = head.next;
            pre = pre.next;
        }

        return true;
    }
}
