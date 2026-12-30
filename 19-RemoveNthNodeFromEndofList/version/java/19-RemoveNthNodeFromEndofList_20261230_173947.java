// Last updated: 30/12/2026, 17:39:47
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
12    public ListNode removeNthFromEnd(ListNode head, int n) {
13        ListNode list1 = new ListNode(0,head);
14        ListNode prev = list1;
15        ListNode curr = head;
16        ListNode temp = head;
17        
18        int i=1;
19
20        while(i<n && temp.next!=null){
21            temp=temp.next;
22            i++;
23        }
24
25        while(temp.next!=null){
26            
27            temp=temp.next;
28            prev=curr;
29            curr=curr.next;
30        }
31        
32        prev.next=curr.next;
33        //System.out.println("Prev = "+prev.next.val);
34       
35        return list1.next;
36
37    }
38}