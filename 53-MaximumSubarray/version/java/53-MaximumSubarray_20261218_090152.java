// Last updated: 12/18/2026, 9:01:52 AM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int currentSum = nums[0];
4        int maxSum = nums[0];
5        for(int i=1;i<nums.length;i++)
6        {
7            currentSum=Math.max(nums[i],nums[i]+currentSum);
8            maxSum = Math.max(maxSum , currentSum);
9        }
10        return maxSum;
11    }
12}