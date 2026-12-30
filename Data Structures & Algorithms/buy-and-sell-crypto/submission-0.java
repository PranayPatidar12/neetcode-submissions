class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int left = 0;
        int right = left+1;

        while(left<right && right<prices.length){

            if(prices[left]<prices[right]){
                int profit = prices[right]-prices[left];
                maxProfit = Math.max(profit, maxProfit);
                right++;
            } else{
                left = right;
                right++;
            }
            }
        return maxProfit;
        
    }
}
