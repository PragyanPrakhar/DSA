class Solution {
    public int maxProfit(int[] prices) {
        int currentProfit = 0;
        int maxProfit = 0;
        int costPrice = prices[0];
        for(int i=1;i<prices.length;i++){
            if(prices[i]>costPrice){
                currentProfit = prices[i]-costPrice;
                maxProfit = Math.max(maxProfit , currentProfit);
            }
            else{
                costPrice = prices[i];
            }
        }
        return maxProfit;
    }
}