// Last updated: 01/01/2027, 13:43:48
1import java.util.HashMap;
2import java.util.Map;
3
4class LRUCache {
5    
6    private Map<Integer,ListNode> map = new HashMap<>();
7    int capacity;
8    int tail=-1;
9    int curr=-1;
10    ListNode head = new ListNode();
11    public LRUCache(int capacity) {
12        this.capacity=capacity;
13    }
14    
15    public int get(int key) {
16
17        if(!map.containsKey(key)){
18            return -1;
19        }
20
21        //Reorder logic
22        
23        reorderNodes(key);
24
25        return map.get(key).val;
26        
27    }
28    
29    public void put(int key, int value) {
30
31        if(map.isEmpty()){
32            
33            map.put(key,new ListNode(key,value));
34            head.next = map.get(key);
35            map.get(key).prev = head;
36            tail = key;
37            return;
38        }
39        
40        if(!map.containsKey(key)){
41            
42            map.put(key,new ListNode(key,value)); //last node
43            map.get(tail).next = map.get(key);
44            map.get(key).prev = map.get(tail);
45            tail=key;
46
47            if(capacity<map.size()){
48                
49                //eviction
50                int removeKey = head.next.key; 
51                head.next=head.next.next; 
52                head.next.prev = head; 
53                map.remove(removeKey);
54                
55            }
56        }else {
57            //update value and reorder listnodes
58            
59            reorderNodes(key);
60
61            map.get(key).key=key;
62            map.get(key).val=value;
63
64        }
65    }
66
67    void reorderNodes(int key){
68        if(map.get(key).next!=null){
69                
70                // 1 -> 2 -> 3 -> 4
71                // 1 -> 3 -> 4 -> 2   
72                map.get(key).next.prev = map.get(key).prev;
73                map.get(key).prev.next = map.get(key).next;
74                
75
76                map.get(tail).next = map.get(key);
77                map.get(key).prev = map.get(tail);
78                map.get(key).next = null;
79                tail=key;
80        }
81    }
82
83    class ListNode{
84        int key;
85        int val;
86        ListNode next;
87        ListNode prev;
88
89        public ListNode(){
90
91        }
92
93        public ListNode(int key,int val){
94            this.key=key;
95            this.val=val;
96        }
97
98        public ListNode(int key,int val,ListNode next){
99            this.key=key;
100            this.val=val;
101            this.next=next;
102        }
103
104        public ListNode(int key,int val,ListNode next, ListNode prev){
105            this.key=key;
106            this.val=val;
107            this.next=next;
108            this.prev=prev;
109        }
110
111    }
112}
113
114/**
115 * Your LRUCache object will be instantiated and called as such:
116 * LRUCache obj = new LRUCache(capacity);
117 * int param_1 = obj.get(key);
118 * obj.put(key,value);
119 */