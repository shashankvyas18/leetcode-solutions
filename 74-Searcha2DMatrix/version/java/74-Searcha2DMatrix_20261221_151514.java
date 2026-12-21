// Last updated: 21/12/2026, 15:15:14
1class Solution {
2    public boolean searchMatrix(int[][] matrix, int target) {
3        
4        int targetRow = 0;
5        int row = matrix.length;
6        int columns = matrix[0].length;
7        int left = 0, right= row-1;
8
9        while(left<=right)
10        {
11            int mid = left + (right - left)/2;
12
13            if(matrix[mid][0] <=target && matrix[mid][columns-1]>=target ) {targetRow=mid; 
14            break; }
15            else if(matrix[mid][columns-1] < target) {left = mid+1; }
16            else { right = mid - 1; }
17        }
18        int rowLeft=0;
19        int rowRight=columns-1;
20
21        while(rowLeft<=rowRight){
22
23            int rowMid = rowLeft + (rowRight - rowLeft)/2;
24
25            if(matrix[targetRow][rowMid]==target) return true;
26            else if(matrix[targetRow][rowMid]>target) rowRight=rowMid-1;
27            else rowLeft=rowMid+1;
28        }
29        
30        return false;
31
32    }
33}