// Last updated: 21/12/2026, 14:09:29
class Solution {
    public String mergeAlternately(String word1, String word2) {
        if(null == word1 || word1.length()==0) return word2;
        if(null == word2 || word2.length()==0) return word1;

        StringBuilder result = new StringBuilder();
        int k = 0;
        int m = 0;
        int i =0;

        int length = word1.length()+word2.length();
        for( i =0;i<=length;i++) {
            if (i % 2 == 0 && k<word1.length()) {
                result.append(word1.charAt(k));
                k++;
            } else if(m<word2.length()){
                result.append(word2.charAt(m));
                m++;
            }
        }

        if( k + m < length ){
            if(k<m){
                result.append(word2.substring(m));
            }
            else if(m<k){
                result.append(word1.substring(k));
            }
        }
        return result.toString();
    }
}