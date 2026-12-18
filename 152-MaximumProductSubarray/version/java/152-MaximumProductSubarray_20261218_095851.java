// Last updated: 12/18/2026, 9:58:51 AM
1class Solution {
2    public int maxProduct(int[] nums) {
3        int max = nums[0];
4        int min = nums[0];
5        int ans = nums[0];
6        for(int i=1;i<nums.length;i++){
7            if(nums[i] < 0){
8                int temp = min;
9                min = max;
10                max = temp;
11            }
12            max = Math.max(nums[i],nums[i]*max);
13            min = Math.min(nums[i],nums[i]*min);
14
15            ans = Math.max(max,ans);
16        }
17        return ans;
18
19    }
20}