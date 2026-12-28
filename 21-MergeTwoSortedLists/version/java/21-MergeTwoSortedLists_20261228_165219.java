// Last updated: 28/12/2026, 16:52:19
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
12    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
13        ListNode prev = new ListNode();
14
15        ListNode curr = prev;
16
17        while(list1!=null && list2!=null){
18
19            if(list1.val <= list2.val){
20                curr.next=list1;
21                list1=list1.next;
22            }
23            else{
24                curr.next=list2;
25                list2=list2.next;
26            }
27            curr=curr.next;
28        }
29
30        if(null!=list1){
31            curr.next=list1;
32        }
33
34        if(null!=list2){
35            curr.next=list2;
36        }
37
38        return prev.next;
39    }
40}