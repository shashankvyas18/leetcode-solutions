// Last updated: 30/12/2026, 23:10:40
1/*
2// Definition for a Node.
3class Node {
4    int val;
5    Node next;
6    Node random;
7
8    public Node(int val) {
9        this.val = val;
10        this.next = null;
11        this.random = null;
12    }
13}
14*/
15
16class Solution {
17    public Node copyRandomList(Node head) {
18
19        
20        Node newHead = new Node(0);
21        Node curr1=head;
22        Node curr2=newHead;
23
24        Map<Node,Node> map = new HashMap<>();
25
26        while(curr1!=null){
27            curr2.val = curr1.val;
28
29            if(curr1.next!=null && map.containsKey(curr1.next)){
30                curr2.next  = map.get(curr1.next);
31            }
32            else if(curr1.next!=null) {
33                curr2.next= new Node(curr1.next.val);
34                map.put(curr1,curr2);
35                map.put(curr1.next,curr2.next);
36            }
37            
38
39            if(curr1.random!=null) {
40                if(curr1==curr1.random){
41                    map.put(curr1,curr2);
42                }
43                if(!map.containsKey(curr1.random)){
44                    map.put(curr1.random, new Node(curr1.random.val));
45                }
46
47            }
48            curr2.random=map.get(curr1.random);
49
50            
51            curr2=curr2.next;
52            curr1=curr1.next;
53
54        }
55
56        return head==null? null:newHead;
57    }
58}