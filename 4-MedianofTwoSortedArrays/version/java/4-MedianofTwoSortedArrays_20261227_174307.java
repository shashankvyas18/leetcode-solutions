// Last updated: 27/12/2026, 17:43:07
1class Solution {
2    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3        
4        if(nums2.length<nums1.length) return findMedianSortedArrays(nums2,nums1);
5
6        int m=nums1.length;
7        int n=nums2.length;
8        
9        int low=0;
10        int high=m;
11
12        int half=(m+n+1)/2;
13        
14        while(low<=high){
15            int i=low+(high-low)/2;
16            int j=half-i;
17
18            int left1 = i==0?Integer.MIN_VALUE:nums1[i-1];
19            int right1 = i==m?Integer.MAX_VALUE:nums1[i];
20
21            int left2 = j==0?Integer.MIN_VALUE:nums2[j-1];
22            int right2= j==n?Integer.MAX_VALUE:nums2[j];
23
24            if(left1<=right2 && left2<=right1){
25                if((m+n)%2==0){
26                    return ((double)Math.max(left1,left2)+Math.min(right1,right2))/2.0;
27                }
28                else{
29                    return Math.max(left1,left2);
30                }
31            }
32            else if(left1>right2){
33                high=i-1;
34            }
35            else{
36                low=i+1;
37            }
38            
39
40        }
41
42        return -1;
43    }
44}