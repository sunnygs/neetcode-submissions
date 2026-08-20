class Solution {
    public int maxProfit(int[] prices) {
        int maxprofit =0, currmin = Integer.MAX_VALUE;
        for(int i=0;i<prices.length;i++){
           if(prices[i] < currmin )
            currmin = prices[i];
            maxprofit = Math.max(maxprofit,prices[i] - currmin);
        }
        return maxprofit;
    }
}
