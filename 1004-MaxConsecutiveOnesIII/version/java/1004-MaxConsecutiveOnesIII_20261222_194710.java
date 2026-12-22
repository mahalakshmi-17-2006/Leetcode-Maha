// Last updated: 12/22/2026, 7:47:10 PM
1class Solution {
2    public int longestOnes(int[] nums, int k) {
3        int left = 0;
4        int zero = 0;
5        int maxlen = 0;
6        for(int right=0;right <nums.length;right++){
7            if(nums[right]==0)
8            zero++;
9
10            while(zero > k){
11                if(nums[left]==0)
12                zero--;
13                left++;
14            }
15
16            maxlen = Math.max(maxlen,right-left+1);
17            
18        }
19        return maxlen;
20    }
21}