// Last updated: 12/24/2026, 3:16:30 PM
1class Solution {
2    public String reverseWords(String s) {
3        String[] words = s.split(" ");
4        String ans="";
5        for(int i=0;i<words.length;i++){
6            String word =words[i];
7            for(int j=word.length()-1;j>=0;j--){
8                ans+=word.charAt(j);
9            }
10            if(i < words.length-1)
11            ans+=" ";
12            
13        }
14        return ans;
15        /*StringBuilder result = new StringBuilder();
16
17        for (String word : words) {
18            StringBuilder rev = new StringBuilder(word);
19            result.append(rev.reverse()).append(" ");
20        }
21
22        return result.toString().trim();*/
23    }
24}