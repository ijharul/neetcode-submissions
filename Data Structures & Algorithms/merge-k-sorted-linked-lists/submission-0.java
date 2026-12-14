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

    public ListNode mergetwolist(ListNode l1,ListNode l2){
        if(l1==null) return l2;
        if(l2==null) return l1;

        if(l1.val<=l2.val){
            l1.next=mergetwolist(l1.next,l2);
            return l1;
        }else{
             l2.next=mergetwolist(l1,l2.next);
             return l2;
        }
    }

    public ListNode partitaionAndMerge(int s , int e , ListNode[] lists){

        if(s>e) return null;

        if(s==e) return lists[s];

        int mid = s + (e - s)/2;

       ListNode L1 = partitaionAndMerge(s,mid,lists);
       ListNode L2 = partitaionAndMerge(mid+1, e , lists);

        return mergetwolist(L1,L2);

    }

    public ListNode mergeKLists(ListNode[] lists) {
        int k = lists.length;

        if(k==0) return null;

        return partitaionAndMerge(0,k-1,lists);
    }
}
