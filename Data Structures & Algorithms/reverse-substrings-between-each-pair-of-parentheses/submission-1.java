class Solution {
    public String reverseParentheses(String s) {
        Stack<Character> st = new Stack<>();
        for(char ch:s.toCharArray()){
            if(ch==')'){
                StringBuilder sb = new StringBuilder();
                while(!st.isEmpty() && st.peek()!='('){
                    sb.append(st.pop());
                }
                st.pop();
                for(int ele=0;ele<sb.length();ele++){
                    st.push(sb.charAt(ele));
                }
            }
            else{
                st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(int i=st.size()-1;i>=0;i--){
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}
// st = d,b,c,a
// sb = 