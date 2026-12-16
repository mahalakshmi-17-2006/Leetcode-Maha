// Last updated: 12/16/2026, 3:52:47 PM
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int count=0;
4        int maxcount=0;
5
6        for(int i=0;i<nums.length;i++){
7            if(nums[i]==1)
8            count++;
9            else
10            count=0;
11
12            maxcount=Math.max(count,maxcount);
13        }
14        return maxcount;
15    }
16}