class Solution {
    public int maxProfit(int[] prices) {
        int profit=0;
        int min=prices[0];
        int curProfit=0;
        for(int i=0;i<prices.length;i++){
            min = Math.min(min,prices[i]);
            curProfit = prices[i]-min;
            profit = Math.max(profit,curProfit);
        }
        return profit;
    }
}
