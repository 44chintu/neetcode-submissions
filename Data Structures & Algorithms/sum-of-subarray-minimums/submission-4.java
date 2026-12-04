class Solution {
    public int sumSubarrayMins(int[] arr) {
        int total = 0;
        Stack<Integer> st = new Stack<>();
        Stack<Integer> st2 = new Stack<>();
        int PSE[] = new int[arr.length];
        int NSE[] = new int[arr.length];

        for(int i=0;i<arr.length;i++){
            while(!st.isEmpty() && arr[i]<=arr[st.peek()]){
                st.pop();
            }
            if(st.isEmpty()){
                PSE[i] = -1;
            }
            else{
                PSE[i] = st.peek();
            }
            st.push(i);
        }
        for(int i=arr.length-1;i>=0;i--){
            while(!st2.isEmpty() && arr[i]<arr[st2.peek()]){
                st2.pop();
            }
            if(st2.isEmpty()){
                NSE[i] = arr.length;
            }
            else{
                NSE[i] = st2.peek();
            }
            st2.push(i);
        }

        for(int i=0;i<arr.length;i++){
            total=(int)((long)(total+(NSE[i]-i)*(i-PSE[i])*arr[i]))%1000000007;
        }
        return total;
    }
}
