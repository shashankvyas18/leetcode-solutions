// Last updated: 21/12/2026, 14:09:47
class Solution {
    public void duplicateZeros(int[] arr) {
        
        for(int i=0;i<arr.length-1;i++){
            
            if(arr[i]==0){

                for(int j= arr.length-2;j>i;j--)
                    arr[j+1]=arr[j];

                i++;
                arr[i]=0;
                
                
            }
        }
        
                
        
    }
}

