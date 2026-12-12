/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int pairSum(ListNode head) {
        // if (head == null || head.next == null || head.next.next == null) return head.val + head.next;

        // 1. Find the middle of the linked list
        ListNode slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 2. Reverse the second half starting from slow
        ListNode prev = null;
        ListNode curr = slow;
        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
        int max=0;
        ListNode itr= head;
        ListNode secondHalf = prev;
        while (secondHalf != null) {
            int sum=itr.val+secondHalf.val;
            max=Math.max(max, sum);
            itr= itr.next;
            secondHalf = secondHalf.next;
        }
        return max;
    }
}