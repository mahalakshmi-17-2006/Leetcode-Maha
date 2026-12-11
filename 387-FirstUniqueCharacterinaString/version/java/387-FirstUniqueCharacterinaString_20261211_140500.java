// Last updated: 12/11/2026, 2:05:00 PM
1class Solution {
2    public int firstUniqChar(String s) {
3        int[] freq = new int[256];
4        for(int i=0;i<s.length();i++){
5            char ch=s.charAt(i);
6            freq[ch-'a']++;
7        }
8        for(int i=0;i<s.length();i++){
9            char ch=s.charAt(i);
10            if(freq[ch-'a']==1){
11                return i;
12            }
13        }
14        return -1;
15    }
16}