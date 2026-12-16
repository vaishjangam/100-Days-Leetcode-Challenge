class Solution {
    public int maxProfit(int[] prices) {
        int minVal = Integer.MAX_VALUE;
        int profit = 0;
        int maxProfit = 0;

        for(int i=0; i<prices.length; i++){
            if(prices[i] < minVal){
                minVal = prices[i];
            }

            profit = prices[i]-minVal;

            maxProfit = Math.max(profit, maxProfit);

        }
        return maxProfit;
    }
}