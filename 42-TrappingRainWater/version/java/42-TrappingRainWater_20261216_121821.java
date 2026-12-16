// Last updated: 12/16/2026, 12:18:21 PM
1class Solution {
2    public int trap(int[] height) {
3        /*int left = 0;
4        int right = height.length - 1;
5        int leftMax = 0;
6        int rightMax = 0;
7        int water = 0;
8        while (left < right) {
9            if (height[left] < height[right]) {
10                if (height[left] >= leftMax) {
11                    leftMax = height[left];
12                } else {
13                    water += leftMax - height[left];
14                }
15                left++;
16            } else {
17                if (height[right] >= rightMax) {
18                    rightMax = height[right];
19                } else {
20                    water += rightMax - height[right];
21                }
22                right--;
23            }
24        }
25        return water;*/
26        int l=0;
27        int r=height.length - 1;
28        int lmax=0;
29        int rmax=0;
30        int water=0;
31        while(l < r){
32            if(height[l] < height[r]){
33                if(height[l] >= lmax){
34                   lmax=height[l];
35                }
36                else{
37                    water+=lmax - height[l];
38                }
39                l++;
40            }
41            else{
42                if(height[r] >= rmax){
43                   rmax=height[r];
44                }
45                else{
46                    water+=rmax - height[r];
47                }
48                r--;
49            }
50        }
51        return water;
52    }
53}