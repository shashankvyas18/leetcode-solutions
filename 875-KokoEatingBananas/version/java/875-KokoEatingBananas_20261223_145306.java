// Last updated: 23/12/2026, 14:53:06
1class Solution {
2    public int minEatingSpeed(int[] piles, int h) {
3        
4        int maxVal = Arrays.stream(piles).max().getAsInt();
5
6        int low=1;
7        int high=maxVal;
8
9        while(low<=high){
10
11            int mid = low+(high-low)/2;
12            int hours = hourCalc(piles,mid);
13        
14            if(hours>h) low=mid+1;
15            else high=mid-1;
16            
17        }
18
19        return low;
20    }
21
22    private int hourCalc(int[] piles, int speed){
23
24        int hours = 0;
25        for(int i=0;i<piles.length;i++){
26            
27            hours+=Math.ceil((double)piles[i]/speed); 
28        }
29        return hours;
30    }
31}