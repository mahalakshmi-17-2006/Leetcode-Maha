// Last updated: 12/23/2026, 4:02:10 PM
1class Solution {
2    public int removeDuplicates(int[] nums) {
3      int i=0;
4      for(int j=1;j<nums.length;j++){
5        if(nums[i]!=nums[j]){
6            nums[++i]=nums[j];
7        }
8        
9      }
10      return i+1;
11    }
12}
13