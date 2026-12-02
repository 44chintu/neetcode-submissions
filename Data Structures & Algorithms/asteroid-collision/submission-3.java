class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for(int ele:asteroids){
            boolean destroyed = false;
            while(!st.isEmpty() && st.peek()>0 && ele<0){
                if(st.peek()<-ele){
                    st.pop();
                }
                else if(st.peek()==-ele){
                    st.pop();
                    destroyed = true;
                    break;
                }
                else{
                    destroyed = true;
                    break;
                }
            }
            if(destroyed==false){
                st.push(ele);
            }           
        }
        int[] res = new int[st.size()];
        for(int i=st.size()-1;i>=0;i--){
            res[i]=st.pop();
        }
        return res;
    }
}