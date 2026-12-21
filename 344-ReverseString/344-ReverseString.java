// Last updated: 21/12/2026, 14:10:39
class Solution {
    public void reverseString(char[] str) {
        for(int i= 0;i<str.length/2;i++){

				char swap = str[i];
				str[i] = str[str.length - i - 1];
				str[str.length - 1 - i] = swap;

		}
    }
}