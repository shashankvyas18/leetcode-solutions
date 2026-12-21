// Last updated: 21/12/2026, 14:10:52
class Solution {
    public void moveZeroes(int[] nums) {
         if (nums.length > 1) {
            int nonZeroP = 0;
            for (int i = 0; i < nums.length; i++) {

                if(nums[i]==0){
                    nonZeroP++;
                }
                else if (nonZeroP>0) {

                    int swap = nums[i];
                    nums[i] = 0;
                    nums[i-nonZeroP] = swap;


                }


            }

        }
    }
}