// Last updated: 21/12/2026, 14:11:33
class Solution {
    public boolean isPalindrome(String s) {

        if(s.length()==1) return true;
        
        int left = 0;
        int right = s.length()-1;
        
        while(left<right){
            if(!Character.isLetterOrDigit(s.charAt(left))){
                left++;
                continue;
            }

            if(!Character.isLetterOrDigit(s.charAt(right))){
                right--;
                continue;
            }

            if(Character.toLowerCase(s.charAt(left))!=Character.toLowerCase(s.charAt(right))){
                return false;
            }

            left++;
            right--;
        }

        return true; 

      // Awesome solution TC: O(N) SC: O(1)
    }
}