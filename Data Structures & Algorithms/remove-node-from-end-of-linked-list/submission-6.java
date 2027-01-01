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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head==null || head.next==null) return null;
        
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode first = dummy;
        for(int i=1;i<=n;i++){
              first = first.next;
        }

        ListNode second = dummy;
        while(first!=null && first.next!=null){
            first = first.next;
            second = second.next;

        }
        
       
        second.next = second.next.next;
        
        return dummy.next;

    }
}
