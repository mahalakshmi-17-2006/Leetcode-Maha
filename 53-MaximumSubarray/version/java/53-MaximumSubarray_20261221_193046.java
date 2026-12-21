// Last updated: 12/21/2026, 7:30:46 PM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int currentSum = nums[0];
4        int maxSum = nums[0];
5        for(int i=1;i<nums.length;i++){
6            currentSum = Math.max(nums[i],nums[i]+currentSum);
7            maxSum = Math.max(currentSum , maxSum);
8        }
9        return maxSum;
10    }
11}