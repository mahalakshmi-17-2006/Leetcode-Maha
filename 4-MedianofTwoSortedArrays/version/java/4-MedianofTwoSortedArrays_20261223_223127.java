// Last updated: 12/23/2026, 10:31:27 PM
1class Solution {
2    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3        if (nums1.length > nums2.length) {
4            return findMedianSortedArrays(nums2, nums1);
5        }
6        int m = nums1.length;
7        int n = nums2.length;
8
9        int low = 0;
10        int high = m;
11
12        while (low <= high) {
13
14            int cut1 = (low + high) / 2;
15            int cut2 = (m + n + 1) / 2 - cut1;
16
17            int left1 = (cut1 == 0) ? Integer.MIN_VALUE : nums1[cut1 - 1];
18            int right1 = (cut1 == m) ? Integer.MAX_VALUE : nums1[cut1];
19
20            int left2 = (cut2 == 0) ? Integer.MIN_VALUE : nums2[cut2 - 1];
21            int right2 = (cut2 == n) ? Integer.MAX_VALUE : nums2[cut2];
22
23            if (left1 <= right2 && left2 <= right1) {
24
25                // Odd total length
26                if ((m + n) % 2 == 1) {
27                    return Math.max(left1, left2);
28                }
29
30                // Even total length
31                return (Math.max(left1, left2)
32                        + Math.min(right1, right2)) / 2.0;
33
34            } else if (left1 > right2) {
35                high = cut1 - 1;
36            } else {
37                low = cut1 + 1;
38            }
39        }
40        return 0.0;
41    }
42}
43