// Last updated: 12/14/2026, 10:12:35 AM
1class Solution {
2    public boolean isAnagram(String s, String t) {
3       /*char[] a=s.toCharArray();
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
14       return false;*/
15       if(s.length()!=t.length())
16       return false;
17
18       HashMap<Character,Integer> map=new HashMap<>();
19       
20       for(int i=0;i<s.length();i++){
21        char ch=s.charAt(i);
22        map.put(ch,map.getOrDefault(ch,0)+1);
23       }
24       for(int i=0;i<t.length();i++){
25        char ch=t.charAt(i);
26        if(!map.containsKey(ch)) {
27            return false;
28        }
29        
30        map.put(ch,map.get(ch)-1);
31        
32        if(map.get(ch) < 0) {
33                return false;
34            }
35       }
36       return true;
37
38
39    }
40}