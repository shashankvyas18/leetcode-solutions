// Last updated: 24/12/2026, 19:23:15
1class Solution {
2    public int findMin(int[] nums) {
3        
4        int left=0,right=nums.length-1;
5
6        while(left<right){
7
8            int mid = left+(right-left)/2;
9
10            if(nums[mid]>nums[right]) left=mid+1;
11            else right=mid;
12        }
13
14        return nums[right];
15    }
16}