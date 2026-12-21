// Last updated: 21/12/2026, 14:10:08
class Solution {
    public int search(int[] nums, int target) {
        
        int left = 0;
        int right = nums.length-1;

        while(left<=right){

            int mid = left + (right-left)/2; //1+(2-1+1)/2 -- 2

            System.out.println("N[mid]="+nums[mid]+" M=" +mid);

            System.out.println("L="+ left+" R= " + right);

            if(nums[mid]==target) return mid;  //0==2 false //3
            else if(nums[mid]<target) left=mid+1; // 3>2 right =2
            else right=mid-1; //-1<2 left=1 

            
        }

        return -1;
        
    }
}