// Last updated: 12/21/2026, 7:26:31 PM
1class Solution {
2    public int maxProfit(int[] prices) {
3        int minprice = prices[0];
4        int maxprofit = 0;
5        for(int i=0;i<prices.length;i++){
6            if( prices[i] < minprice){
7                minprice = prices[i];
8            }
9            int profit = prices[i]-minprice;
10            if(profit > maxprofit){
11                maxprofit = profit;
12            }
13        }
14        return maxprofit;
15    }
16}