// Last updated: 12/10/2026, 9:44:52 PM
1class Solution {
2
3    public int[] searchRange(int[] nums, int target) {
4
5        int first = findFirst(nums, target);
6        int last = findLast(nums, target);
7
8        return new int[]{first, last};
9    }
10
11    // Find first occurrence
12    private int findFirst(int[] nums, int target) {
13        
14        int left=0;
15        int right=nums.length-1;
16        int ans=-1;
17
18        while(left <= right){
19            int mid = left + (right-left)/2;
20            if(nums[mid] == target){
21                ans=mid;
22                right = mid - 1;
23            }
24            else if(nums[mid] < target){
25                left= mid + 1;
26            }
27            else{
28                right=mid-1;
29            }
30        }
31        return ans;
32    }
33
34    // Find last occurrence
35    private int findLast(int[] nums, int target) {
36
37        int left = 0;
38        int right = nums.length - 1;
39        int ans = -1;
40
41        while (left <= right) {
42
43            int mid = left + (right - left) / 2;
44
45            if (nums[mid] == target) {
46                ans = mid;
47                left = mid + 1;    // search on right side
48            }
49            else if (nums[mid] < target) {
50                left = mid + 1;
51            }
52            else {
53                right = mid - 1;
54            }
55        }
56
57        return ans;
58    }
59}
60