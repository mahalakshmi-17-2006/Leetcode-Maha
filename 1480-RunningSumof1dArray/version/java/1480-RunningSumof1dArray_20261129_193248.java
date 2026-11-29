// Last updated: 11/29/2026, 7:32:48 PM
1class Solution {
2    public int[] runningSum(int[] nums) {
3        for(int i=1;i<nums.length;i++){
4            nums[i]=nums[i]+nums[i-1];
5
6        }
7        return nums;
8    }
9}