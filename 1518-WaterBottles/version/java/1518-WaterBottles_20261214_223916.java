// Last updated: 12/14/2026, 10:39:16 PM
1class Solution {
2    public int numWaterBottles(int numBottles, int numExchange) {
3        int sum = numBottles;
4        while(numBottles >= numExchange){
5            numBottles -= numExchange;
6            numBottles += 1;
7            sum++;
8        }
9        return sum;
10    }
11}