// 7. Stock Price Single Buy-Then-Sell Best Profit
// Scenario
// Investor Neha reviews daily share prices across 6 trading days ([70, 15, 50, 30, 65, 40]). She may buy on one day and sell strictly on a later day to earn the largest single-trade profit possible (or 0 if prices only drop).
// Track the lowest buying price seen so far as you step forward and compare today's potential sale profit against the best seen.
// 1. Buy Before Sell: Always update minimum price seen strictly up to today.
// 2. Output: Print best profit and buy/sell prices.
// Problem Requirement
// Find the maximum profit from one buy followed by one later sell across 6 daily prices.
// Sample Input
// Daily Prices (Rs): [70, 15, 50, 30, 65, 40]
// Sample Output
// Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65)

public class StockPriceSingleBuySellBestProfit {
    public static int findProfit(int[] stock){
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int i=0; i<stock.length; i++){
            if(buyPrice < stock[i]){
                int profit = stock[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit);
            }else{
                buyPrice = stock[i];
            }
        }
        return maxProfit;
    }
    public static void main(String args[]){
        int[] stock = {70, 15, 50, 30, 65, 40};
        int profit = findProfit(stock);
        System.out.println("Best Trade Profit : Rs "+ profit);
    }
}
