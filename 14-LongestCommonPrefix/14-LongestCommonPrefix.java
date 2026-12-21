// Last updated: 21/12/2026, 14:12:47
class Solution {
    public String longestCommonPrefix(String[] strs) {
        
        Arrays.sort(strs);
        
       while(strs[0].length()>0){
			if(!strs[strs.length-1].startsWith(strs[0])){
				strs[0]=strs[0].substring(0,strs[0].length()-1);
				System.out.println(Arrays.toString(strs));
			} else {
				break;
			}
		}
        return strs[0];
        
    }
}