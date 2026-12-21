// Last updated: 21/12/2026, 14:12:53
class Solution {
    public int maxArea(int[] height) {
        
        int left = 0;
        int right=height.length-1;

        int max_water = 0;

        while(left<right){

            int curr_height = Math.min(height[left],height[right]);
            int curr_width = right-left;

            int area = curr_width*curr_height;
            max_water = area>max_water?area:max_water;

            if(height[left]<height[right]){
                left++;
            }
            else{
                right--;
            }
        }

        return max_water;
    }
}