// Last updated: 12/21/2026, 4:16:27 PM
1class Solution {
2    public List<List<Integer>> subsets(int[] nums) {
3        List<List<Integer>> result=new ArrayList<>();
4        result.add(new ArrayList<>());
5        for(int num:nums){
6            int size=result.size();
7            for(int i=0;i<size;i++){
8                List<Integer> temp=new ArrayList<>(result.get(i));
9                temp.add(num);
10                result.add(temp);
11            }
12
13        }
14        return result;
15    }
16}