// Last updated: 12/15/2026, 10:15:46 AM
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
16/*int n=nums.length-1;
17      int i=0;
18      for(int j=1;j<n;j++){
19        if(nums[i]!=nums[j]){
20           i++;
21           nums[i]=nums[j];
22        }
23        
24      }
25      return i+1;*/
26 