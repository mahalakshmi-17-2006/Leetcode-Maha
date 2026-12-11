// Last updated: 12/11/2026, 1:40:28 PM
1class Solution {
2    public boolean isAnagram(String s, String t) {
3       char[] a=s.toCharArray();
4       char[] b=t.toCharArray();
5
6       Arrays.sort(a);
7       Arrays.sort(b);
8
9       if(Arrays.equals(a,b))
10       {
11       return true;
12       }
13
14       return false;
15
16    }
17}