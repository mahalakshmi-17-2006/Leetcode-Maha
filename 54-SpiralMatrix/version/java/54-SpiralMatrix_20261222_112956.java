// Last updated: 12/22/2026, 11:29:56 AM
1class Solution {
2    public List<Integer> spiralOrder(int[][] matrix) {
3        List<Integer> result = new ArrayList<>();
4        int top=0;
5        int bottom = matrix.length-1;
6        int left=0;
7        int right = matrix[0].length-1;
8
9        while(top <= bottom && left <= right){
10            //left to right
11            for(int i=left;i<=right;i++){
12                result.add(matrix[top][i]);
13            }
14            top++;
15            //top to bottom
16            for(int i=top;i<=bottom;i++){
17                result.add(matrix[i][right]);
18            }
19            right--;
20            //right to left
21            if(top <= bottom){
22                for(int i=right;i>=left;i--){
23                    result.add(matrix[bottom][i]);
24                }
25                bottom--;
26            }
27            //bottom to top
28            if(left <= right){
29                for(int i=bottom;i>=top;i--){
30                    result.add(matrix[i][left]);
31                }
32                left++;
33            }
34
35        }
36        return result;
37    }
38}