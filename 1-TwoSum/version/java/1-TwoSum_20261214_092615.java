// Last updated: 12/14/2026, 9:26:15 AM
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3        /*for(int i=0;i<nums.length;i++){
4            for(int j=i+1;j<nums.length;j++){
5                if(nums[i]+nums[j] == target){
6                    return new int[]{i,j};
7                }
8            }
9            
10        }*/
11        HashMap<Integer,Integer> map = new HashMap<>();
12        for(int i=0;i<nums.length;i++){
13            int need = target - nums[i];
14
15            if(map.containsKey(need)){
16                return new int[]{map.get(need),i};
17            }
18            map.put(nums[i], i);
19        }
20
21
22        return new int[]{};
23    }
24}