// Last updated: 31/12/2026, 20:23:46
1class Solution {
2    public int findDuplicate(int[] nums) {
3    
4        int slow = 0;
5        int fast = 0;
6
7        do {
8            slow = nums[slow];
9            fast = nums[nums[fast]];
10        } while(slow != fast);
11
12        slow = 0;
13        while(slow != fast){
14            slow = nums[slow];
15            fast = nums[fast];
16        }
17
18        return slow;
19    }
20}