// Last updated: 12/10/2026, 12:04:27 PM
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int n=gain.length;
4        int[] alt=new int[n+1];
5        alt[0]=0;
6        //alt[1]=gain[0];
7        int max=alt[0];
8        for(int i=1;i<alt.length;i++){
9           alt[i]=alt[i-1]+gain[i-1];
10           if(alt[i] > max){
11            max=alt[i];
12           }
13        }
14        return max;
15
16    }
17}