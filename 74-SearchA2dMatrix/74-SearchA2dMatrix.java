// Last updated: 21/12/2026, 15:26:07
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        
        int targetRow = 0;
        int row = matrix.length;
        int columns = matrix[0].length;
        int left = 0, right= row-1;

        while(left<=right)
        {
            int mid = left + (right - left)/2;

            if(matrix[mid][0] <=target && matrix[mid][columns-1]>=target ) {targetRow=mid; 
            break; }
            else if(matrix[mid][columns-1] < target) {left = mid+1; }
            else { right = mid - 1; }
        }
        int rowLeft=0;
        int rowRight=columns-1;

        while(rowLeft<=rowRight){

            int rowMid = rowLeft + (rowRight - rowLeft)/2;

            if(matrix[targetRow][rowMid]==target) return true;
            else if(matrix[targetRow][rowMid]>target) rowRight=rowMid-1;
            else rowLeft=rowMid+1;
        }
        
        return false;

    }
}