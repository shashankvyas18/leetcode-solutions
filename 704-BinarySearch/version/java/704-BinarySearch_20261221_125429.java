// Last updated: 21/12/2026, 12:54:29
1class Solution {
2    public int search(int[] nums, int target) {
3        
4        int left = 0;
5        int right = nums.length-1;
6
7        while(left<=right){
8
9            int mid = left + (right-left)/2; //1+(2-1+1)/2 -- 2
10
11            System.out.println("N[mid]="+nums[mid]+" M=" +mid);
12
13            System.out.println("L="+ left+" R= " + right);
14
15            if(nums[mid]==target) return mid;  //0==2 false //3
16            else if(nums[mid]<target) left=mid+1; // 3>2 right =2
17            else right=mid-1; //-1<2 left=1 
18
19            
20        }
21
22        return -1;
23        
24    }
25}