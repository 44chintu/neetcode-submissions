class Solution {
    public int calculate(String s) {
        Stack<String> st = new Stack<>();
        Stack<String> st2 = new Stack<>();
        int l=0;
        while(l<s.length()){
            if(s.charAt(l)==' '){
                l++;
                continue;
            }

            else if(!st.isEmpty() && st.peek().equals("*")){
                int val = 0;
                while(l<s.length() && Character.isDigit(s.charAt(l))){
                    val = val*10+(s.charAt(l)-'0');
                    l++;
                }
                st.pop();
                int a = Integer.parseInt(st.pop());
                st.push(a*val+"");
            }
            else if(!st.isEmpty() && st.peek().equals("/")){
                int val = 0;
                while(l<s.length() && Character.isDigit(s.charAt(l))){
                    val = val*10+(s.charAt(l)-'0');
                    l++;
                }
                st.pop();
                int a = Integer.parseInt(st.pop());
                st.push(a/val+"");
            }

            else if(s.charAt(l)=='+' || s.charAt(l)=='-' || s.charAt(l)=='*' || s.charAt(l)=='/'){
                st.push(s.charAt(l)+"");
                l++;
            }
            else{
                int val = 0;
                while(l<s.length() && Character.isDigit(s.charAt(l))){
                    val = val*10+(s.charAt(l)-'0');
                    l++;
                }
                st.push(val+"");
            }
        }
        while(!st.isEmpty()){
            st2.push(st.pop());
        }
        while(!st2.isEmpty() && st2.size()>1){
            int a = Integer.parseInt(st2.pop());
            String op = st2.pop();
            int b = Integer.parseInt(st2.pop());
            if(op.equals("+")){
                st2.push(a+b+"");
            }
            else{
                st2.push(a-b+"");
            }
        }
        return Integer.parseInt(st2.peek());
    }
}