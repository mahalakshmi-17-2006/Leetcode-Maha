// Last updated: 12/18/2026, 12:11:28 PM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3       int n = nums.length;
4       int i=0;
5       for(int j=1;j<n;j++){
6        if(nums[i]!=nums[j]){
7            nums[++i]=nums[j];
8        }
9       }
10       return i+1;
11    }
12}
13