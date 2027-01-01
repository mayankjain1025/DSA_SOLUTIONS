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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        // ListNode dummy=new ListNode (-1);
        // dummy.next=list1;
        ListNode point = list1;
        ListNode temp= null;
        ListNode temp1=null;
        int idx =1;
        while(point!=null){
            if(idx==a){
                temp= point;
            }
            else if(idx == b + 2){
                temp1= point;
                // if(idx!=b){
                //     temp1= point;
                // }
                // else if () {
                //     temp1 = point;
                // }
                // else{
                //     ListNode temp1=null;
                // }
                
            }
            point=point.next;
            idx++;
        }
        temp.next=list2;
        ListNode p2 =list2;
        while(p2.next!=null){
            p2=p2.next;
        }
        p2.next=temp1;
        return list1;
    }
}