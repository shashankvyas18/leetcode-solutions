// Last updated: 21/12/2026, 14:10:35
class Solution {
    public String reverseVowels(String s) {
        char[] word = s.toCharArray();
        
        int start = 0;
        int end = s.length()-1;

        while(start<end){

            if("aeiouAEIOU".indexOf(s.charAt(start))>=0){
                if("aeiouAEIOU".indexOf(s.charAt(end))>=0){
                    char temp = word[start];
                    word[start] = word[end];
                    word[end] = temp;
                    start++;
                    end--;
                }else{
                    end--;
                }
            }
            else{
                start++;
                
            }
        }

        String result = new String(word);
        return  result;
    }
}