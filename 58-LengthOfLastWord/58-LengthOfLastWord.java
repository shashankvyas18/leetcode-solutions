// Last updated: 21/12/2026, 14:11:56
class Solution {
    public int lengthOfLastWord(String s) {
        String m = s.trim();
        
        return(m.length()-1-m.lastIndexOf(" "));
    }
}