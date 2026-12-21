// Last updated: 21/12/2026, 14:10:11
class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        if(flowerbed.length==1 && n==1){
            if(flowerbed[0]==0)
                return true;
            else
                return false;
        }
        
    
        int countplace = 0;
        for(int i =0;i<flowerbed.length && countplace<n;i++){
            if(flowerbed[i] == 0) {
                if((i>0 && i<flowerbed.length-1 && flowerbed[i-1]==0 && flowerbed[i+1]==0)
                        || (i==0 && flowerbed[i+1]==0)
                        || (i==flowerbed.length-1 && flowerbed[i-1]==0)){
                    flowerbed[i]=1;
                    countplace++;
                }
            }
        }

        return countplace-n>=0?true:false;
    }
}