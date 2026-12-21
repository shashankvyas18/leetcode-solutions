// Last updated: 21/12/2026, 14:11:35
class Solution {
    public int maxProfit(int[] prices) {

		int left = prices[0];
		int max_profit = 0;
		
		for(int i=1;i<prices.length;i++){
			if(prices[i]<left){
				left = prices[i];
			}
			
            max_profit = Math.max(max_profit,prices[i]-left);
			
		}
		return max_profit;
    }
}