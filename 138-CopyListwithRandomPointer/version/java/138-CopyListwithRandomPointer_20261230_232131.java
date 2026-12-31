// Last updated: 30/12/2026, 23:21:31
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
17   public Node copyRandomList(Node head) {
18        // Starting nodes
19        if(head==null){
20            return head;
21        }
22        Node head2= new Node(0);
23        Node dummy = head;
24        Node dummy2= head2;
25
26        HashMap<Node,Node> mapping = new HashMap<>();
27
28        while(dummy != null){
29            dummy2.val=dummy.val;
30            mapping.put(dummy,dummy2);
31            dummy2.next = (dummy.next != null) ? new Node(0): null;
32            dummy= dummy.next;
33            dummy2=dummy2.next;
34        }
35        dummy=head;
36        dummy2=head2;
37        while( dummy != null){
38            if(dummy.random==null){
39                dummy2.random=null;
40            }
41            else{
42                dummy2.random=mapping.get(dummy.random);
43            }
44            dummy=dummy.next;
45            dummy2=dummy2.next;
46        }
47
48        return head2;
49    }
50}