public class BuyAndSellStock {
    static int findMaxProfit(int[] prices){
        int min = prices[0];
        int maxProfit = 0;
        for (int i = 0; i < prices.length; i++) {
            min = Math.min(min,prices[i]);
            maxProfit = Math.max(maxProfit,prices[i]-min);
        }
        return maxProfit;
    }
    public static void main(String[] args) {
        int[] prices = {7, 6, 4, 3, 1};
        System.out.println(findMaxProfit(prices));
    }
}
