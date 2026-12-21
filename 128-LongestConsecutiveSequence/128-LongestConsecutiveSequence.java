// Last updated: 21/12/2026, 14:11:22
class Solution {
    public int longestConsecutive(int[] nums) {

        Set<Integer> seqset = new HashSet<>();
        int maxLength = 0;

        for(int i : nums){
            seqset.add(i);
        }


        for(int i: seqset){
            if(!seqset.contains(i-1)){
                int count=0;
                while(seqset.contains(i)){
                    i++;
                    count++;
                }

                maxLength=Math.max(count,maxLength);
            }
        }


        return maxLength;

    }
}