// Last updated: 12/15/2026, 9:25:27 AM
1class Solution {
2    public int[] twoSum(int[] numbers, int target) {
3        int l=0;
4        int r=numbers.length - 1;
5        int sum=0;
6        while(l < r){
7            sum = numbers[l]+numbers[r];
8
9            if(sum == target){
10                return new int[] {l+1,r+1};
11            }
12            else if(sum < target){
13                l++;
14            }
15            else{
16                r--;
17            }
18        }
19        return new int[]{};
20    }
21}