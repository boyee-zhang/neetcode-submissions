class Solution {
    public int maxProfit(int[] prices) {
        
        int max = 0;
        
        int left = 0;
        int right = 1;
        int n = prices.length;

        while(right < n)
        {
            if(prices[left] < prices[right])
            {
                max = Math.max(max,prices[right] - prices[left]);
                right ++;
            }
            else
            {
                left = right;
                right ++;
            }
        }

        return max;
    }
}
