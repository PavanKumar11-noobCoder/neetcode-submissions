class Solution {
    public int maxProfit(int[] prices) {
        int maxDiff = 0, maxAmount = 0;
        for (int index = prices.length - 1; index >= 0; index--) {
            maxAmount = Math.max(maxAmount, prices[index]);
            maxDiff = Math.max(maxDiff, maxAmount - prices[index]);
        }
        return maxDiff;
    }
}
