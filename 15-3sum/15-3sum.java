// Last updated: 21/12/2026, 14:12:44
class Solution {
    public List<List<Integer>> threeSum(int[] nums) {


        if(nums.length==0 || null == nums) return new ArrayList<>();

        Set<List<Integer>> temp = new HashSet<>();

        Arrays.sort(nums);

        for(int i=0;i<nums.length-2;i++){

            int left = i+1;
            int right = nums.length-1;

            while(left<right){
                int sum = nums[left]+nums[right]+nums[i];
                if(sum>0){
                    right--;
                }
                else if(sum<0){
                   left ++;
                }
                else{
                    temp.add(Arrays.asList(nums[i],nums[left],nums[right]));
                    left++;
                    right--;
                }     
            }

            
        }

        return new ArrayList<>(temp);
        }

    
}