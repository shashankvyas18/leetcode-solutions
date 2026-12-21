// Last updated: 21/12/2026, 14:12:00
class Solution {
    public int trap(int[] height) {
        
        int left=0, right=height.length-1;

        int leftMax = 0;
        int rightMax = 0;
        int ans=0;

        while(left<right){
            leftMax = Math.max(leftMax,height[left]); //left=5 leftMax=2 height[left]=0

            rightMax = Math.max(rightMax,height[right]); //right=9 //rightMax=2 height[right]

            ans += rightMax<leftMax?rightMax-height[right--]:leftMax-height[left++]; //ans = 2 left++=5
            
        }

        return ans;
    }
}