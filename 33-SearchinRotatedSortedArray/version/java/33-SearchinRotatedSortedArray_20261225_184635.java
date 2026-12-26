// Last updated: 25/12/2026, 18:46:35
1class Solution {
2    public int search(int[] nums, int target) {
3        
4        int left = 0;
5        int right = nums.length-1;
6
7        int output = -1;
8
9        while(left<=right){
10
11            int mid = left+(right-left)/2;
12            if(nums[mid]==target) return mid;
13            if(nums[mid]<nums[right]){
14             if(nums[mid]<target && nums[right]>=target){
15                left=mid+1;
16             }
17             else{
18                right=mid-1;
19             }
20            }
21            else{
22                if(nums[left]<=target && nums[mid]>target){
23                    right=mid-1;
24                }
25                else{
26                    left=mid+1;
27                }
28            }
29        }
30
31        return -1;
32    }
33}