// Last updated: 12/18/2026, 11:36:03 AM
1class Solution {
2    public boolean searchMatrix(int[][] matrix, int target) {
3        int m = matrix.length;
4        int n = matrix[0].length;
5
6        int l=0;
7        int r= m*n -1;
8        while(l <= r){
9            int mid = l + (r - l)/2;
10            int row = mid / n;
11            int col = mid % n;
12            if(matrix[row][col]==target){
13                return true;
14            }
15            else if(matrix[row][col] < target){
16                l = mid+1;
17            }
18            else{
19                r = mid -1;
20            }
21        }
22        return false;
23        
24    }
25}
26
27