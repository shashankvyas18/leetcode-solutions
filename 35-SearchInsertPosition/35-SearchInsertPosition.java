// Last updated: 21/12/2026, 14:12:17
class Solution {
    public int searchInsert(int[] nums, int target) {
        int j=0;
        int pos=0;
        for(j=0;j<nums.length;j++){
            if(nums[j]==target){
                return j;
            }
            else if(nums[j]>target){
                pos=j;
                break;
            }
                
        }
        
        return pos==0?j:pos;
    }
}