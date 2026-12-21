// Last updated: 21/12/2026, 14:12:30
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
        
        if(null == head || head.next == null) return head;
        
        ListNode temp = head.next;
        head.next = swapPairs(head.next.next);
        temp.next = head;
      
        
        return temp;
    }
}