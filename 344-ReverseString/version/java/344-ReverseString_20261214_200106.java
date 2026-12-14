// Last updated: 12/14/2026, 8:01:06 PM
1class Solution {
2    public void reverseString(char[] s) {
3        int n=s.length;
4        int l=0;
5        int r=n-1;
6        while(l < r){
7            char temp = s[l];
8            s[l]=s[r];
9            s[r]=temp;
10            l++;
11            r--;
12        }
13        
14    }
15}