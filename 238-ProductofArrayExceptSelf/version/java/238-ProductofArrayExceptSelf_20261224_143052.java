// Last updated: 12/24/2026, 2:30:52 PM
1class Solution {
2    public int[] productExceptSelf(int[] nums) {
3        int n = nums.length;
4        int[] answer = new int[n];
5
6        answer[0] = 1;
7
8        for (int i = 1; i < n; i++) {
9            answer[i] = answer[i - 1] * nums[i - 1];
10        }
11        int suffix = 1;
12
13        for (int i = n - 1; i >= 0; i--) {
14            answer[i] = answer[i] * suffix;
15            suffix = suffix * nums[i];
16        }
17
18        return answer;
19    }
20}