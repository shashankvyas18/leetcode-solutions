// Last updated: 30/12/2026, 23:56:30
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
13        int carry=0;
14        ListNode result = new ListNode(0);
15        ListNode curr = result;
16        while(l1!=null && l2!=null){
17
18            int nodeSum=l1.val+l2.val+carry;
19            
20            result.val = nodeSum%10; 
21            carry=nodeSum/10; 
22            if(l1.next != null || l2.next !=null ){
23                result.next=new ListNode();
24                result=result.next;
25            }
26            l1=l1.next;
27            l2=l2.next;
28            
29        }
30
31        while(l1!=null){
32            int nodeSum = l1.val+carry;
33            result.val = nodeSum%10; 
34            carry=nodeSum/10; 
35
36            if(l1.next != null ){
37                result.next=new ListNode();
38                result=result.next;
39            }
40
41            l1=l1.next;
42        }
43
44        while(l2!=null){
45            int nodeSum = l2.val+carry;
46            result.val = nodeSum%10; 
47            carry=nodeSum/10; 
48
49            if(l2.next !=null ){
50                result.next=new ListNode();
51                result=result.next;
52            }
53
54            l2=l2.next;
55        }
56
57        if(carry!=0){
58            result.next = new ListNode(carry);
59            result=result.next;
60        }
61
62        return curr;
63        
64    }
65}