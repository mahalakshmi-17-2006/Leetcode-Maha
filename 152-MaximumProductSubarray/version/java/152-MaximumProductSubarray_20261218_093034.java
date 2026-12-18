// Last updated: 12/18/2026, 9:30:34 AM
1class Solution {
2    public int maxProduct(int[] nums) {
3        int maxProduct = nums[0];
4        int minProduct = nums[0];
5        int answer = nums[0];
6
7        for (int i = 1; i < nums.length; i++) {
8
9            int num = nums[i];
10            if (num < 0) {
11                int temp = maxProduct;
12                maxProduct = minProduct;
13                minProduct = temp;
14            }
15
16            maxProduct = Math.max(num, maxProduct * num);
17            minProduct = Math.min(num, minProduct * num);
18
19            answer = Math.max(answer, maxProduct);
20        }
21
22        return answer;
23    }
24}