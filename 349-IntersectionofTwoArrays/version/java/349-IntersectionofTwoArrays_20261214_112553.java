// Last updated: 12/14/2026, 11:25:53 AM
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        HashSet<Integer> set=new HashSet<>();
4        HashSet<Integer> res=new HashSet<>();
5        for(int i : nums1){
6            set.add(i);
7        }
8        for(int i:nums2){
9            if(set.contains(i)){
10                res.add(i);
11            }
12        }
13        int[] ans=new int[res.size()];
14        int i=0;
15        for(int num : res){
16            ans[i++]=num;
17        }
18        return ans;
19
20    }
21}
22/*HashSet<Integer> set = new HashSet<>();
23        HashSet<Integer> result = new HashSet<>();
24        for (int num : nums1) {
25            set.add(num);
26        }
27        for (int num : nums2) {
28            if (set.contains(num)) {
29                result.add(num);
30            }
31        }
32        int[] ans = new int[result.size()];
33        int i = 0;
34        for (int num : result) {
35            ans[i++] = num;
36        }
37        return ans;*/