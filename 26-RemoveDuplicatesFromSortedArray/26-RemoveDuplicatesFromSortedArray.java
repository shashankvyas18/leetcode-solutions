// Last updated: 21/12/2026, 14:12:26
class Solution {
    public int removeDuplicates(int[] nums) {
    
         if(nums.length<=1) return nums.length;

        for(int i=0;i<nums.length ;i++){ //[1,1,2]
            for(int j=i+1;j<nums.length && nums[i]==nums[j] && nums[i]!=101;j++) {
                    nums[j] = 101;
            }
        }

        Arrays.sort(nums);

        int i=0;

        while( i<nums.length && nums[i]!=101){
            i++;
        }

        return i;
    }
}