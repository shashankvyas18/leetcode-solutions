// Last updated: 29/12/2026, 14:03:53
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
11
12class Solution {
13    public void reorderList(ListNode head) {
14
15        ListNode firstHalf = head;
16        ListNode secondHalf = head;
17
18        while(secondHalf.next!=null && secondHalf.next.next != null){
19            firstHalf=firstHalf.next;
20            secondHalf=secondHalf.next.next;
21        }
22
23        secondHalf=firstHalf.next;
24        firstHalf.next=null;
25        firstHalf=head;
26        ListNode reversedHalf = reverse(secondHalf);
27        ListNode prev= new ListNode();
28        ListNode temp = new ListNode();
29        while(firstHalf!=null && reversedHalf!=null){
30            temp.next=firstHalf.next;
31            firstHalf.next=reversedHalf;
32            prev.next=reversedHalf.next;
33            reversedHalf.next=temp.next;
34            firstHalf=temp.next;
35            reversedHalf=prev.next;
36        }
37    }        
38
39    private ListNode reverse(ListNode head){
40        ListNode prev = new ListNode();
41        ListNode curr = head;
42        ListNode temp = new ListNode();
43
44        while(curr!=null){
45            temp.next = curr.next;
46            curr.next = prev.next;
47            prev.next=curr;
48            curr=temp.next;
49        }
50
51        return prev.next;
52    }
53}
54
55