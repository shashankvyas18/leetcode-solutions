// Last updated: 27/12/2026, 12:18:00
1class TimeMap extends HashMap<String,TreeMap<Integer,String>>{
2 
3    public TimeMap() {
4    }
5    
6    public void set(String key, String value, int timestamp) {
7
8        if(!this.containsKey(key))
9            this.put(key,new TreeMap<>());
10        this.get(key).put(timestamp,value);
11        
12    }
13    
14    public String get(String key, int timestamp) {
15        if(!this.containsKey(key)) return "";
16
17        TreeMap<Integer,String> treeMap = this.get(key);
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