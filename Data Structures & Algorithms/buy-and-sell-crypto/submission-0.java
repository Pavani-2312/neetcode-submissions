class Solution {
    public int maxProfit(int[] prices) {
        int cur = prices[0];
        int max = 0, n = prices.length;
        for(int i = 1; i < n; i++){
            if(prices[i] < cur) cur = prices[i];
            max = Math.max(max, prices[i] - cur);
        }
        return max;
    }
}
