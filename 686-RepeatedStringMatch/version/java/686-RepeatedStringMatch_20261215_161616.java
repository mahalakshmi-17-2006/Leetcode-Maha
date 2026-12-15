// Last updated: 12/15/2026, 4:16:16 PM
1class Solution {
2    public int repeatedStringMatch(String a, String b) {
3       StringBuilder sb = new StringBuilder();
4       int count=0;
5       while(sb.length() < b.length()){
6        sb.append(a);
7        count++;
8       }
9       if(sb.toString().contains(b)){
10           return count;
11       }
12       sb.append(a);
13       count++;
14        if(sb.toString().contains(b)){
15           return count;
16       }
17       return -1;
18    }
19}