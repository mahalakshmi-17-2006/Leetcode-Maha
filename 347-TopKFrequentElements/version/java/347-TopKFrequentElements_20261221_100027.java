// Last updated: 12/21/2026, 10:00:27 AM
1class Solution {
2    public int[] topKFrequent(int[] nums, int k) {
3        int n = nums.length;
4        HashMap<Integer,Integer> map=new HashMap<>();
5        for(int i=0;i<n;i++){
6            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
7        }
8        int index=0;
9        int[] result = new int[k];
10        while(index < k){
11            int max=0;
12            int ele=0;
13            for(int key :map.keySet()){
14                if(map.get(key) >max ){
15                    max = map.get(key);
16                    ele = key;
17                }
18               
19            }
20            result[index]=ele;
21            map.remove(ele);
22            index++;
23        }
24        return result;
25    }
26}