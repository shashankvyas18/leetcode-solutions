// Last updated: 21/12/2026, 14:10:32
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
      List<Integer>[] buckets = new List[nums.length+1];

	  Map<Integer,Integer> frequencyMap = new HashMap<>();

	  for(int i : nums){
		frequencyMap.put(i,frequencyMap.getOrDefault(i,0)+1);
	  }

	  for(Map.Entry<Integer,Integer> entry: frequencyMap.entrySet())
	  {
		int frequency = entry.getValue();
		if(buckets[frequency]==null) {
			buckets[frequency]=new ArrayList<>();
		}
		buckets[frequency].add(entry.getKey());
	  }

	  int[] res = new int[k];
	  int count=0;
	  for(int index = buckets.length-1;index>0&&count<k;index--){
			if(buckets[index]!=null){
				for(Integer integer: buckets[index]){
					res[count++]=integer;
				}
			}
			
		}
		return res;
    }
}