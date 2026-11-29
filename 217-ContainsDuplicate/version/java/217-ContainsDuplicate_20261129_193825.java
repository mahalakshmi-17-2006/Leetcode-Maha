// Last updated: 11/29/2026, 7:38:25 PM
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        Set<Integer> s= new HashSet<>();
4        /*for(int ele : nums){
5            s.add(ele);
6            
7        }
8        return s.size()!=nums.length;*/
9        for(int ele : nums){
10            if(!s.add(ele))
11            return true;
12        }
13        return false;
14    }
15}