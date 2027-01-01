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
    public ListNode reverseList(ListNode head) {
        
        ListNode cur,next,prev;
        cur = head;
        prev = next = null;

        // while(cur!=null){
        //     next = cur.next;
        //     cur.next = prev;
        //     prev = cur;
        //     cur = next;

        // }

        //return prev;
        return  reverse(head);


    }

    ListNode reverse(ListNode head){
        if(head==null || head.next==null) return head;

        ListNode nextHead = reverse(head.next);
        head.next.next = head;
        head.next = null;
        return nextHead;
    }
}
