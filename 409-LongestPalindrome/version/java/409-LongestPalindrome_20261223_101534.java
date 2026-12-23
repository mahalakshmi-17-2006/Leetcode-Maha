// Last updated: 12/23/2026, 10:15:34 AM
1class Solution {
2    public int longestPalindrome(String s) {
3        HashMap<Character,Integer> map = new HashMap<>();
4
5        for(int i=0;i<s.length();i++){
6            char ch=s.charAt(i);
7            map.put(ch,map.getOrDefault(ch,0)+1);
8        }
9        int c=0;
10        boolean odd=false;
11        for(int freq : map.values()){
12            if(freq%2==0){
13                c+=freq;
14            }
15            else{
16                c+=freq-1;
17                odd=true;
18            }
19            
20        }
21        if(odd==true){
22                c++;
23        }
24        return c;
25    }
26}
27