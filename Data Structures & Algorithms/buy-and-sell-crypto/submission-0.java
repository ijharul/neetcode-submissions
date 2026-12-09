class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int maxProfit = 0;
        int currProfit = 0;
        int minBuy = prices[0];
        for(int i=1; i<n; i++){ 
            currProfit=prices[i]-minBuy;
            maxProfit=Math.max(maxProfit,currProfit);
            minBuy=Math.min(minBuy,prices[i]);  
        }

        return maxProfit;
    }
}
