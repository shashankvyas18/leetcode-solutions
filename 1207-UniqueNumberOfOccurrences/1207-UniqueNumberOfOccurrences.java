// Last updated: 21/12/2026, 14:09:45
class Solution {
    public boolean uniqueOccurrences(int[] arr) {
       Map<Integer,Integer> countMap = new HashMap<>();
        Set<Integer> values = new HashSet<>();

        for(int i:arr){

            countMap.put(i,countMap.getOrDefault(i,0) + 1);

        }

        for(Integer integer: countMap.keySet()){
            values.add(countMap.get(integer));
        }

        return countMap.size()==values.size();
    }
}