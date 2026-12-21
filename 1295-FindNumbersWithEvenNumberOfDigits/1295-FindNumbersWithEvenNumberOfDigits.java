// Last updated: 21/12/2026, 14:09:32
class Solution {
    public int findNumbers(int[] nums) {
        
        int evenNum = 0;
        int digits = 0;
        
        for(int n: nums){
            if( n < 1000 ){
                if(n<100){
                    if(n < 10)
                        digits = 1;
                    else
                        digits = 2;    
                } else{ //100<=n<1000
                    digits=3;
                }
            } else { //1000<=n<100000
                if (n <10000){ //1000<=n<10000
                    digits = 4;
                } else {
                    if(n<100000){ //10000<=n<100000
                         digits=5;
                    } else {
                        digits=6;
                    }
                }
            }
            
            
            if(digits%2 ==0)
                evenNum++;
            
        }
        return evenNum;
    }
}