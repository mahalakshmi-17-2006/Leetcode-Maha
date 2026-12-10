// Last updated: 12/10/2026, 12:20:23 PM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3       int n=nums.length;
4       int i=0;
5       for(int j=1;j<n;j++){
6        if(nums[j]!=nums[i]){
7            i++;
8            nums[i]=nums[j];
9            
10        }
11       }
12       return i+1;
13       
14    }
15}
16 