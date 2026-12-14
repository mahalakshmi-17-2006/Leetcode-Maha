// Last updated: 12/14/2026, 10:08:36 PM
1class Solution {
2    public String longestCommonPrefix(String[] strs) {
3        if(strs==null || strs.length==0){
4            return "";
5        }
6
7        String pf = strs[0];
8        for(int i=1;i<strs.length;i++){
9            while(strs[i].indexOf(pf)!=0){
10                pf=pf.substring(0,pf.length()-1);
11                if(pf.isEmpty())
12                return "";
13            }
14        }
15        return pf;
16    }
17}