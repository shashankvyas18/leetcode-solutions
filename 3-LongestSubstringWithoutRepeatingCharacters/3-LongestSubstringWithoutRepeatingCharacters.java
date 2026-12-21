// Last updated: 21/12/2026, 14:13:05
class Solution {
    public int lengthOfLongestSubstring(String s) {

        if (s.length()==0) return 0;

        int left = 0;
        int right = 0;

        StringBuilder resultStr = new StringBuilder();
        int maxL = 1;
        resultStr.append(s.charAt(0));
        right++;

        while( right< s.length()){

            if(resultStr.indexOf(String.valueOf(s.charAt(right)))==-1){
               // System.out.println("Right = "+right+ " " +resultStr.toString());
                resultStr.append(s.charAt(right));
                
                right++;
                if(resultStr.length()> maxL){
                    maxL=resultStr.length();
                }
            }
            else {
               // System.out.println("Left = "+left+" "+resultStr.toString());
                resultStr.deleteCharAt(0);
                left++;
            }

        }

        return maxL;
        
    }
}