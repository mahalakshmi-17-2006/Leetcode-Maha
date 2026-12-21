// Last updated: 12/21/2026, 10:33:17 PM
1class Solution {
2    public List<List<String>> solveNQueens(int n) {
3        List<List<String>> result = new ArrayList<>();
4        char[][] board = new char[n][n];
5        for(int i=0;i<n;i++){
6            Arrays.fill(board[i],'.');
7        }
8        solve(0,board,result,n);
9        return result;
10    }
11    public void solve(int row,char[][] board,List<List<String>> result,int n){
12        if(row==n){
13            List<String> temp = new ArrayList<>();
14            for(int i=0;i<n;i++){
15            temp.add(new String(board[i]));
16            }
17        result.add(temp);
18        return;
19        }
20        
21        for(int col=0;col<n;col++){
22            if(isSafe(row,col,board,n)){
23                board[row][col]='Q';
24
25                solve(row+1,board,result,n);
26
27                board[row][col]='.';
28            }
29        }
30    }
31    public boolean isSafe(int row,int col,char[][] board,int n){
32        for(int i=0;i<row;i++){
33            if(board[i][col]=='Q')
34            return false;
35        }
36        int i=row-1;
37        int j=col-1;
38        while(i>=0 && j>=0){
39            if(board[i][j]=='Q')
40            return false;
41            i--;
42            j--;
43        }
44        i=row-1;
45        j=col+1;
46        while(i>=0 && j<n){
47            if(board[i][j]=='Q')
48            return false;
49            i--;
50            j++;
51        }
52        return true;
53    }  
54    
55}