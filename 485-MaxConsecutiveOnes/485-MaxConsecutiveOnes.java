// Last updated: 21/12/2026, 14:10:14
class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int value = 0;
        int count = 0;
        
        for(int i: nums){
            if(i==1){
                value=value+1;
            } else {
                value = 0;
            }
            
            if(count<value){
                     count=value;
            }
           
        }
        return count;
    }
}