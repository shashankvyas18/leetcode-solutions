// Last updated: 21/12/2026, 14:10:59
class Solution {
public boolean isAnagram(String s, String t) {

    if (s.length() != t.length()) return false;
	Map<Character,Integer> anagramsMap = new HashMap<>();		

	for(char character : s.toCharArray()){
		anagramsMap.put(character, anagramsMap.getOrDefault(character, 0)+1);
	}

	for(char targetChar : t.toCharArray()){
        
        int count = anagramsMap.getOrDefault(targetChar,0);
        if (count == 0) return false;

        anagramsMap.put(targetChar, count - 1);
	}

    return true;
}
}