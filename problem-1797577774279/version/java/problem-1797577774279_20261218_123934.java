// Last updated: 12/18/2026, 12:39:34 PM
1class Solution {
2    public int searchInsert(int[] nums, int target) {
3        int flag = 1;
4        for(int i=0;i<nums.length;i++){
5            if(nums[i]==target){
6                flag=0;
7                return i;
8            }
9        }
10        int ind=0;
11        if(flag==1){
12            for(int i=0;i<nums.length;i++){
13                if(nums[i]<target)
14                ind++;
15            }
16        }
17        return ind;
18        
19    }
20}