// Last updated: 12/10/2026, 11:36:57 AM
1class Solution {
2    public int searchInsert(int[] nums, int target) {
3        int flag=1;
4        int ind=0;
5        for(int i=0;i<nums.length;i++){
6            if(nums[i]==target){
7                flag=0;
8                return i;
9                
10            }
11        }
12        if(flag==1){
13            for (int i=0;i<nums.length;i++){
14                if(nums[i]<target){
15                    ind++;
16                }
17            }
18        }
19        return ind;
20        
21    }
22}