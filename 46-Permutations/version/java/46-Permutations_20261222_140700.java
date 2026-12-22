// Last updated: 12/22/2026, 2:07:00 PM
1class Solution {
2    public List<List<Integer>> permute(int[] nums) {
3        List<List<Integer>> result = new ArrayList<>();
4        result.add(new ArrayList<>());
5        for(int num:nums){
6            List<List<Integer>> newresult=new ArrayList<>();
7
8            for(List<Integer> list:result){
9                for(int i=0;i<=list.size();i++){
10                    List<Integer> temp = new ArrayList<>(list);
11                    temp.add(i,num);
12                    newresult.add(temp);
13                }
14            }
15            result = newresult;
16        }
17        return result;
18    }
19}
20
21