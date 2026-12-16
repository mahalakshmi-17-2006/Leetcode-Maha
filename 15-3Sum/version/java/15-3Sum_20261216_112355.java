// Last updated: 12/16/2026, 11:23:55 AM
1class Solution {
2    public List<List<Integer>> threeSum(int[] nums) {
3        List<List<Integer>> result = new ArrayList<>();        
4        Arrays.sort(nums);
5        
6        for (int i = 0; i < nums.length - 2; i++) {            
7            if (i > 0 && nums[i] == nums[i - 1]) {
8                continue;
9            }
10            
11            int left = i + 1;
12            int right = nums.length - 1;
13            
14            while (left < right) {
15                
16                int sum = nums[i] + nums[left] + nums[right];
17                
18                if (sum == 0) {
19                    
20                    result.add(Arrays.asList(
21                        nums[i], nums[left], nums[right]
22                    ));
23                    
24                    while (left < right && nums[left] == nums[left + 1]) {
25                        left++;
26                    }
27                    
28                    while (left < right && nums[right] == nums[right - 1]) {
29                        right--;
30                    }
31                    
32                    left++;
33                    right--;
34                    
35                } else if (sum < 0) {
36                    left++;
37                } else {
38                    right--;
39                }
40            }
41        }
42        
43        return result;
44    }
45}
46
47