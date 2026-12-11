// Last updated: 12/11/2026, 10:17:46 AM
1class Solution {
2    public int sumOddLengthSubarrays(int[] arr) {
3        int n=arr.length;
4        int sum=0;
5        for(int i=0;i<n;i++){
6            for(int j=i;j<n;j++){
7                int subsum=0;
8                for(int k=i;k<=j;k++){
9                    subsum += arr[k];
10                }
11                if((j-i + 1) % 2 !=0){
12                    sum+=subsum;
13                }
14            }
15        }
16        return sum;
17    }
18}