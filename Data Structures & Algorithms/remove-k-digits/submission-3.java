class Solution {
    public String removeKdigits(String num, int k) {
        Stack<Integer> st = new Stack<>();
        StringBuilder sb = new StringBuilder();
        for(char ch:num.toCharArray()){
            int val = ch-'0';
            while(!st.isEmpty() && val<st.peek() && k>0){
                st.pop();
                k--;
            }
            st.push(val);
        }
        while(k>0 && !st.isEmpty()){
            st.pop();
            k--;
        }
        while(!st.isEmpty()){
            sb.append(st.pop());
        }
        if(sb.length()==0) return "0";
        sb.reverse();
        while(sb.length()>1 && sb.charAt(0)=='0'){
            sb.deleteCharAt(0);
        }
        return sb.toString();
    }
}
