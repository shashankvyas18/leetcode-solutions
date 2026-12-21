// Last updated: 21/12/2026, 14:13:07
class Solution {
    public int[] twoSum(int[] nums, int target) {
    
        Map<Integer,Integer> numsMap = new HashMap<>();

		for(int i=0; i<nums.length; i++){
		
			if( !numsMap.containsKey(target - nums[i])){
				numsMap.put(nums[i],i);
			}
			else {
				return new int[]{i,numsMap.get(target-nums[i])};
			}
		}
        return null;
    }
}