// Last updated: 27/12/2026, 19:51:54
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public ListNode reverseList(ListNode head) {
13        
14        ListNode prev = new ListNode();
15        ListNode curr = head;
16        
17        ListNode temp = new ListNode();
18
19        while(curr!=null){
20            temp.next=curr.next;
21            curr.next=prev.next;
22            prev.next=curr;
23            curr=temp.next;
24        }
25
26        return prev.next;
27
28        
29    }
30}