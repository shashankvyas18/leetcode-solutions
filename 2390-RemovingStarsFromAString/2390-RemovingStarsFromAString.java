// Last updated: 21/12/2026, 14:09:34
class Solution {
    public String removeStars(String s) {
        int i=0;

        StringBuilder sb = new StringBuilder();

        while(i<s.length()){

            if('*' == s.charAt(i)){
                     
                    sb.deleteCharAt(sb.length() - 1);
                
            }
            else{
                sb.append(s.charAt(i));

            }
            i++;
        }



        return sb.toString();
    }
}