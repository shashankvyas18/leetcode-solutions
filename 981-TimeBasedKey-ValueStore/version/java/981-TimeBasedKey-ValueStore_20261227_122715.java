// Last updated: 27/12/2026, 12:27:15
1class TimeMap{
2
3    private final Map<String,TreeMap<Integer,String>> map = new HashMap<>();
4    public TimeMap() {
5    }
6    
7    public void set(String key, String value, int timestamp) {
8
9        map.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp,value);
10        
11    }
12    
13    public String get(String key, int timestamp) {
14        if(!map.containsKey(key)) return "";
15
16        TreeMap<Integer,String> treeMap = map.get(key);
17        Integer treeKey = treeMap.floorKey(timestamp);
18        return treeKey==null?"":treeMap.get(treeKey);
19    }
20
21
22}
23
24/**
25 * Your TimeMap object will be instantiated and called as such:
26 * TimeMap obj = new TimeMap();
27 * obj.set(key,value,timestamp);
28 * String param_2 = obj.get(key,timestamp);
29 */