// Last updated: 12/17/2026, 11:12:10 AM
1class Solution {
2    public boolean canConstruct(String ransomNote, String magazine) {
3     HashMap<Character,Integer> map=new HashMap<>();
4     for(int i=0;i<magazine.length();i++){
5        char ch=magazine.charAt(i);
6        map.put(ch,map.getOrDefault(ch,0)+1);
7     }
8     for(int i=0;i<ransomNote.length();i++){
9        char ch = ransomNote.charAt(i);
10        if(!map.containsKey(ch) || map.get(ch)==0)
11        return false;
12
13        map.put(ch,map.get(ch)-1);
14        
15        
16     }
17     return true;
18     
19    }
20}