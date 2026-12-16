class Solution {
    public int maxProfit(int[] prices) {
        int buyingPrice = prices[0];
        int profit = 0;

        for(int i=0; i<prices.length; i++){
            if(prices[i] < buyingPrice){
                buyingPrice = prices[i];
            }else{
                int currProfit = prices[i] - buyingPrice;
                profit = Math.max(currProfit, profit);
            }

        }

        return profit;
        
    }
}