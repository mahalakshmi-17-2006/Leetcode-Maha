// Last updated: 12/25/2026, 12:04:52 PM
1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
3       List<Integer> result = new ArrayList<>();
4       int n=nums.length;
5       for(int i=0;i<n;i++){
6        int index =Math.abs(nums[i])-1;
7        if(nums[index]>0){
8            nums[index]= -nums[index];
9        }
10       }
11       for(int i=0;i<n;i++){
12        if(nums[i]>0){
13            result.add(i+1);
14        }
15       }
16       return result;
17    }
18}
19
20