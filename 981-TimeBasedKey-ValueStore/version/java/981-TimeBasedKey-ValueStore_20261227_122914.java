// Last updated: 27/12/2026, 12:29:14
1class TimeMap{
2
3    private final Map<String,TreeMap<Integer,String>> map;
4    public TimeMap() {
5        map=new HashMap();
6    }
7    
8    public void set(String key, String value, int timestamp) {
9
10        map.computeIfAbsent(key, k -> new TreeMap<>()).put(timestamp,value);
11        
12    }
13    
14    public String get(String key, int timestamp) {
15        if(!map.containsKey(key)) return "";
16
17        TreeMap<Integer,String> treeMap = map.get(key);
18        Integer treeKey = treeMap.floorKey(timestamp);
19        return treeKey==null?"":treeMap.get(treeKey);
20    }
21
22
23}
24
25/**
26 * Your TimeMap object will be instantiated and called as such:
27 * TimeMap obj = new TimeMap();
28 * obj.set(key,value,timestamp);
29 * String param_2 = obj.get(key,timestamp);
30 */