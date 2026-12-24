// Last updated: 12/24/2026, 2:16:52 PM
1class Solution {
2    public double findMaxAverage(int[] nums, int k) {
3        int sum = 0;
4        for(int i=0;i<k;i++){
5            sum+= nums[i];
6        }
7        int maxSum=sum;
8        for(int i=k;i<nums.length;i++){
9            sum=sum + nums[i] - nums[i-k];
10        
11        if(sum > maxSum)
12        {
13            maxSum=sum;
14        }
15        }
16        return (double) maxSum/k;
17    }
18}
19