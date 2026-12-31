// Last updated: 30/12/2026, 23:59:27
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
12    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
13        ListNode head1 = new ListNode(0);
14        ListNode dummy= head1;
15        int sum=0, carry=0;
16
17        while(l1 != null && l2 != null){
18            sum=l1.val+l2.val+carry;
19            carry=0;
20            if(sum<10){
21                dummy.val=sum;
22            }
23            else{
24                carry=sum/10;
25                dummy.val=sum%10;
26            }
27            if(l1.next != null || l2.next != null){
28                dummy.next=new ListNode(0);
29                dummy=dummy.next;
30            }
31            l1=l1.next;
32            l2=l2.next;
33            // dummy=dummy.next;
34        }
35
36        //l2 becomes null, so carry plus l1
37        while(l1 != null){
38            sum=l1.val+carry;
39            carry=0;
40            if(sum<10){
41                dummy.val=sum;
42            }
43            else{
44                carry=sum/10;
45                dummy.val=sum%10;
46            }
47            if(l1.next != null ){
48                dummy.next=new ListNode(0);
49                dummy=dummy.next;
50            }
51            l1=l1.next;
52            // dummy=dummy.next;
53        }
54
55
56        //l1 becomes null, so carry plus l2
57        while(l2 != null){
58            sum=l2.val+carry;
59            carry=0;
60            if(sum<10){
61                dummy.val=sum;
62            }
63            else{
64                carry=sum/10;
65                dummy.val=sum%10;
66            }
67            if(l2.next != null ){
68                dummy.next=new ListNode(0);
69                dummy=dummy.next;
70            }
71            l2=l2.next;
72            // dummy=dummy.next;
73        }
74
75        //carry>0 add extra digit for carry
76        if(l1 ==null && l2 == null && carry >0){
77            dummy.next=new ListNode(0);
78            dummy=dummy.next;
79            dummy.val=carry;
80            dummy.next=null;
81        }
82        // else{
83        //     //dummy=null;
84        // }
85        return head1;
86    }
87}