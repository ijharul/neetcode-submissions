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
    public void reorderList(ListNode head) {
       if(head==null || head.next==null){
         return;
       }

        ListNode slow=head;
        ListNode fast=head;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;           
        }

        ListNode sec= slow.next;
        slow.next=null;

        //reverse the second list
        ListNode prev=null;
        ListNode curr=sec;
        
        while(curr!=null){
            ListNode next = curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        ListNode t1=head;
        ListNode t2=prev;

        while(t2!=null){
           ListNode next1=t1.next;
           ListNode next2=t2.next;
            
           t1.next=t2;
           t2.next=next1;

           t1=next1;
           t2=next2;
           
        }

    }
}
