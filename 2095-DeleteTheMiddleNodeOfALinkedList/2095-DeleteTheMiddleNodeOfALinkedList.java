// Last updated: 21/12/2026, 14:09:31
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
    public ListNode deleteMiddle(ListNode head) {
         if(head == null || head.next == null) { head = null; return head; }
        ListNode temp = head;
        int right = 0;
        while (temp.next != null){
            temp = temp.next;
            right++;
        }
        int left = 0;



        while (left<right-2){
            left++; right--;
        }

        ListNode leftNode = head;

        for (int i =0;i<left;i++){
            leftNode = leftNode.next;
        }
        
        ListNode temp2 = leftNode.next;
        leftNode.next = leftNode.next.next;
        temp2 =null;
        temp = null;
        leftNode = null;

        return head;
    }
}