// Last updated: 21/12/2026, 14:10:06
class Solution {
    public boolean backspaceCompare(String s, String t) {
        StringBuilder sbs = new StringBuilder();

        int i =0;
        while( i<s.length()){
            if(s.charAt(i) == '#'){
                if(i>0 && sbs.length()>0)
                    sbs.deleteCharAt(sbs.length()-1);
            }
            else {
                sbs.append(s.charAt(i));
            }
            i++;
        }
        s = sbs.toString();
        sbs.delete(0,sbs.length());
        i=0;
        while(i<t.length()){
            if(t.charAt(i) == '#'){
                if(i>0 && sbs.length()>0)
                    sbs.deleteCharAt(sbs.length()-1);
            }
            else {
                sbs.append(t.charAt(i));
            }
            i++;
        }
        t=sbs.toString();

        return s.equals(t);
    }
}