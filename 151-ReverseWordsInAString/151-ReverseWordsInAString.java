// Last updated: 21/12/2026, 14:11:18
class Solution {
    public String reverseWords(String s) {
        StringBuilder result = new StringBuilder();

        List<String> stringList = Arrays.asList(s.trim().split("\\s+"));

        for(int i=stringList.size()-1;i>0;i--){
            result.append(stringList.get(i)).append(" ");
        }

        result.append(stringList.get(0));

        return result.toString();
    }
}