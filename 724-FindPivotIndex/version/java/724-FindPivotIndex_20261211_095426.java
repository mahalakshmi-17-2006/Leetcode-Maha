// Last updated: 12/11/2026, 9:54:26 AM
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int n=nums.length;
4        int ts=0;
5        for(int i=0;i<n;i++){
6            ts+=nums[i];
7        }
8        int ls=0;
9    
10        for(int i=0;i<n;i++){
11            int rs= ts - ls - nums[i];
12            if(rs==ls){
13                return i;
14            }
15            ls+=nums[i];
16        }
17        return -1;
18    }
19}
20
21
22