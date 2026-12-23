// Last updated: 12/23/2026, 3:21:48 PM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3      int i=0;
4      for(int j=i+1;j<nums.length;j++){
5        if(nums[i]!=nums[j]){
6            i++;
7        }
8        nums[i]=nums[j];
9      }
10      return i+1;
11    }
12}
13