// 22. Stock Price Single Buy-Then-Sell Best Profit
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

import java.util.*;
public class StockPriceSingleBuyThenSellBestProfit {
    public void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for(int i=0; i<n; i++) arr[i] = sc.nextInt();
        int minPrice = arr[0], maxProfit = 0, buyPrice = arr[0], sellPrice = arr[0];
        for(int i=1;i<n;i++){
            if(arr[i] < minPrice) {
                minPrice = arr[i];
                buyPrice = arr[i];
            }
            else{
                int profit = arr[i] - minPrice;
                if(profit > maxProfit) {
                    maxProfit = profit;
                    sellPrice = arr[i];
                }
            }
        }
        System.out.println("Best Trade Profit: Rs " + maxProfit);
        System.out.println("Buy Price: Rs " + buyPrice);
        System.out.println("Sell Price: Rs " + sellPrice);
    }
}