// Last updated: 12/14/2026, 9:48:27 AM
1class Solution {
2    public int firstUniqChar(String s) {
3        /*int[] freq = new int[256];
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
14        return -1;*/
15        HashMap<Character,Integer> map=new HashMap<>();
16        char[] arr = s.toCharArray();
17        for(int i=0;i<arr.length;i++){
18            char ch=arr[i];
19            map.put(ch,map.getOrDefault(ch,0)+1);
20        }
21        for(int i=0;i<arr.length;i++){
22            char ch=arr[i];
23            if(map.get(ch)==1){
24                return i;
25            }
26        }
27        return -1;
28    }
29}