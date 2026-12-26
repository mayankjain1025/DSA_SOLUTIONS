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
    public ListNode swapPairs(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode prev = dummy;
        ListNode curr =head;
        while(prev.next != null && prev.next.next!=null){
            ListNode temp1=curr.next;
            curr.next=curr.next.next;
            prev.next = temp1;
            temp1.next =curr;
            prev=curr;
            curr=curr.next;
        }
        return dummy.next;





        // while (prev.next != null && prev.next.next != null) {
        //     ListNode first = prev.next;
        //     ListNode second = prev.next.next;

        //     // Rewire pointers to swap the pair
        //     first.next = second.next;
        //     second.next = first;
        //     prev.next = second;

        //     // Move prev to the end of the swapped pair
        //     prev = first;
        // }

        // return dummy.next;
    }
}