// Last updated: 21/12/2026, 14:11:14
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
        if(head == null || head.next == null) return  head;
      ListNode reversed = null;

      while(head.next != null){
        ListNode current = new ListNode(head.val, null);

        if( reversed != null){
        current.next = reversed;

      }
        reversed = current;
        head=head.next;
    }

      head.next = reversed;
      reversed = head;
      return reversed;
    }
}