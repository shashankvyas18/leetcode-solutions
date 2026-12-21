// Last updated: 21/12/2026, 14:10:49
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
    public ListNode oddEvenList(ListNode head) {
        if(head == null ) return null;
        int length =0;
        ListNode count = head;
        while(count.next != null){
            count = count.next;
            length++;
        }

        ListNode fast = head;

        for(int j =0;j<length;j=j+2){
            ListNode temp = fast.next;

            fast.next = fast.next.next;
            temp.next = null;


            ListNode copy = head;
            
            while(copy.next != null)
                copy = copy.next;

            copy.next = temp;
            fast = fast.next;
            
        }


        return  head;
    }
}