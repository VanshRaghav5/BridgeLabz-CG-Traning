package Day6;

import java.util.Scanner;

/*21. Stock Price Single Buy-Then-Sell Best Profit
Scenario
Investor Ne7ha reviews daily share prices across 6 trading days ([70, 15, 50, 30, 65, 40]). She may buy on one day and sell strictly on a later day to earn the largest single-trade profit possible (or 0 if prices only drop).
Track the lowest buying price seen so far as you step forward and compare today's potential sale profit against the best seen.
1. Buy Before Sell: Always update minimum price seen strictly up to today.
2. Output: Print best profit and buy/sell prices.
Problem Requirement
Find the maximum profit from one buy followed by one later sell across 6 daily prices.
Sample Input


Daily Prices (Rs): [70, 15, 50, 30, 65, 40]
Sample Output


Best Trade Profit: Rs 50 (Buy @ Rs 15, Sell @ Rs 65)
 */
public class stockbestprofit {

    // Non-static method following camelCase naming convention
    public void findBestTrade(int[] prices) {
        if (prices == null || prices.length == 0) {
            System.out.println("No prices provided.");
            return;
        }

        int minPrice = prices[0];
        int bestProfit = 0;
        int bestBuy = prices[0];
        int bestSell = prices[0];

        // Start from index 1 so selling always happens on a later day than buying
        for (int i = 1; i < prices.length; i++) {
            int profit = prices[i] - minPrice;

            if (profit > bestProfit) {
                bestProfit = profit;
                bestBuy = minPrice;
                bestSell = prices[i];
            }

            if (prices[i] < minPrice) {
                minPrice = prices[i];
            }
        }

        if (bestProfit > 0) {
            System.out.printf("Best Trade Profit: Rs %d (Buy @ Rs %d, Sell @ Rs %d)%n",
                    bestProfit, bestBuy, bestSell);
        } else {
            System.out.println("Best Trade Profit: Rs 0");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] prices = new int[n];
        for (int i = 0; i < n; i++) {
            prices[i] = sc.nextInt();
        }

        stockbestprofit trader = new stockbestprofit();
        trader.findBestTrade(prices);

        sc.close();
    }
}