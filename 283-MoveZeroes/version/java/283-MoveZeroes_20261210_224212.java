// Last updated: 12/10/2026, 10:42:12 PM
1class Solution {
2    public void moveZeroes(int[] a) {
3        int n=a.length;
4        int l=0;
5        for(int r=0;r<n;r++){
6            if(a[r]!=0){
7                int t=a[l];
8                a[l]=a[r];
9                a[r]=t;
10                l++;
11            }
12            
13        }
14    }
15}