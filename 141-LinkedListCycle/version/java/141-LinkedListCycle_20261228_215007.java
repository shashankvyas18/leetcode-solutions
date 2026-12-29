// Last updated: 28/12/2026, 21:50:07
1/**
2 * Definition for singly-linked list.
3 * class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode(int x) {
7 *         val = x;
8 *         next = null;
9 *     }
10 * }
11 */
12public class Solution {
13    public boolean hasCycle(ListNode head) {
14        ListNode slow = head;
15
16        ListNode fast = head;
17
18        
19
20        while(fast != null && fast.next!=null){
21
22
23            if(slow.next==fast.next.next){
24                return true;
25            }
26            slow=slow.next;
27            fast=fast.next.next;
28          //  System.out.print("Slow val = "+slow.val+" slow.next= "+ slow.next.val + " head="+head.val);
29
30        }
31        return false;
32    }
33}