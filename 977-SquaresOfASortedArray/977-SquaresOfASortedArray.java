// Last updated: 21/12/2026, 14:09:49
class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] squared = new int[nums.length];
        int k=0;
        for(int i:nums){
            squared[k]=i*i;
            k++;
        }
        for(int i=0;i<squared.length;i++){
            for(int j=0; j<squared.length;j++){
                if(squared[i]<squared[j]){
                       int swap=squared[j];
                        squared[j]=squared[i];
                        squared[i]=swap;
                }
            }
           
        }
        return squared;
        
        
    }
}