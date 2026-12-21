// Last updated: 21/12/2026, 14:10:29
/** 
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is higher than the picked number
 *			      1 if num is lower than the picked number
 *               otherwise return 0
 * int guess(int num);
 */

public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int i =1;
        while(i<=n){
            int mid = i+(n-i)/2;
            
            int res = guess(mid);
            if( res == 0 ) return mid;

            if( res == 1 ) i = mid+1;

            if( res == -1 ) n = mid -1;
        }
        return -1;
    }
}