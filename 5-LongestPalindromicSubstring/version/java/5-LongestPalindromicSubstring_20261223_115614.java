// Last updated: 12/23/2026, 11:56:14 AM
1/*class Solution {
2    public String longestPalindrome(String s) {
3        if (s.length() < 2) {
4            return s;
5        }
6
7        int start = 0;
8        int end = 0;
9
10        for (int i = 0; i < s.length(); i++) {
11
12            int len1 = expandFromCenter(s, i, i);
13            int len2 = expandFromCenter(s, i, i + 1);
14            int len = Math.max(len1, len2);
15
16            if (len > end - start + 1) {
17                start = i - (len - 1) / 2;
18                end = i + len / 2;
19            }
20        }
21
22        return s.substring(start, end + 1);
23    }
24
25    private int expandFromCenter(String s, int left, int right) {
26        while (left >= 0 &&
27               right < s.length() &&
28               s.charAt(left) == s.charAt(right)) {
29
30            left--;
31            right++;
32        }
33
34        return right - left - 1;
35    }
36}*/
37class Solution {
38    public String longestPalindrome(String s) {
39       String ans="";
40       for(int i=0;i<s.length();i++){
41        for(int j=i;j<s.length();j++){
42            int l=i;
43            int r=j;
44            boolean flag = true;
45            while(l < r){
46                if(s.charAt(l)!=s.charAt(r)){
47                    flag=false;
48                    break;
49                }
50                l++;
51                r--;
52            }
53            if(flag && j-i+1 > ans.length()){
54                ans =s.substring(i,j+1);
55            }
56        }
57       } 
58       return ans;
59    }
60}