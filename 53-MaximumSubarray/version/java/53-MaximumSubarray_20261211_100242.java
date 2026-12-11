// Last updated: 12/11/2026, 10:02:42 AM
1class Solution {
2    public int maxSubArray(int[] nums) {
3        int currentsum= nums[0];
4        int maxsum=nums[0];
5        for(int i=1;i<nums.length;i++){
6            currentsum = Math.max(nums[i] , nums[i]+currentsum);
7            maxsum = Math.max(currentsum , maxsum);
8        }
9        return maxsum;
10    }
11}