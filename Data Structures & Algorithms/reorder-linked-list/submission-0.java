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

        if(head==null || head.next==null) return;

        ListNode fast = head,slow = head;

        while(fast!=null && fast.next!=null) {
            fast = fast.next.next;
            slow = slow.next;

        } 

        ListNode second = slow.next;
        slow.next = null;

        ListNode cur = second, prev=null, next = null;
        while(cur!=null){
            next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;

        }

        second = prev;

        ListNode dummy = new ListNode(0);
        ListNode node = dummy;


        while(head!=null && second!=null){
            ListNode next1 = head.next;
            ListNode next2 = second.next;
            node.next = head;
            head.next = second;

            node = second;
            head = next1;
            second = next2;
            


        }

        if(head!=null) node.next = head;
        

        head = dummy.next;


        
    }
}
