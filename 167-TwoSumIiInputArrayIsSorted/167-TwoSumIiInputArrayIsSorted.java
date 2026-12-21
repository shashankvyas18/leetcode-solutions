// Last updated: 21/12/2026, 14:11:16
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        if(numbers.length<=2) return new int[]{1,2};

        int left = 0;
        int right = numbers.length - 1;

        while(left<right){

            if(numbers[right]+numbers[left] > target){
                right--;
            }
            else if(numbers[right]+numbers[left] < target)
            {
                left++;
            }
            else {
                return new int[]{left+1,right+1}; 
            }                    
            
        }
        return new int[]{left+1,right+1}; 
    }
}