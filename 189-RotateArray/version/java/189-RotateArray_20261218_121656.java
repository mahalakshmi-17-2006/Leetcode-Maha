// Last updated: 12/18/2026, 12:16:56 PM
1class Solution {
2    public void rotate(int[] nums, int k) {
3        int n = nums.length;
4        int[] rot=new int[n];
5        for(int i=0;i<n;i++){
6            rot[(i+k)%n]=nums[i];
7        }
8        for(int i=0;i<n;i++){
9            nums[i]=rot[i];
10        }
11    }
12}