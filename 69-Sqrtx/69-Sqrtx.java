// Last updated: 21/12/2026, 14:11:41
class Solution {
    public int mySqrt(int x) {
        int sub = 1;
        int i=0;
        while(x>0){
            x=x-sub;
            sub+=2;
            i++;
        }
        return x<0?i-1:i;
    }
}