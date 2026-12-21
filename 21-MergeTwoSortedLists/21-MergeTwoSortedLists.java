// Last updated: 21/12/2026, 14:12:41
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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        
         if (list1 == null ) return list2;
        if (list2 == null ) return list1;

        if(list1.val>list2.val){ 
            list2.next = mergeTwoLists(list1,list2.next);//2,1   //2,1
            return list2;
        } else {  //2,4
            list1.next = mergeTwoLists(list1.next,list2); //3,4
            return list1;
        }
        
    }
}