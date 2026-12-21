// Last updated: 12/21/2026, 7:39:02 PM
1class Solution {
2    public boolean isValid(String s) {
3    Stack<Character> st = new Stack<>();
4    for(char ch:s.toCharArray()){
5       if(ch== '['||ch== '{'||ch== '('){
6        st.push(ch);
7       }
8       else{
9        if(st.isEmpty()){
10            return false;
11        }
12        else{
13            char top = st.pop();
14            if((ch== '}' && top!= '{') || (ch==']' &&top!= '[' ) || (ch==')' && top!='('))
15            return false;
16        }
17       }
18    }
19    return st.isEmpty();
20    }
21}
22