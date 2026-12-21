// Last updated: 21/12/2026, 14:13:03
class Solution {
    public boolean isPalindrome(int x) {
        
        if(x<0) return false;

        int result = 0;
        int temp = x;
        while(temp != 0){
            
            result = result*10 + temp%10;
            temp = temp/10;

        }

        return x==result;
        
    }
}