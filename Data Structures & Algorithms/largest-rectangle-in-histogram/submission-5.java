class Solution {
    public int largestRectangleArea(int[] heights) {
        long maxRect=0;
        Stack<Integer> st = new Stack<>();
        Stack<Integer> st2 = new Stack<>();
        int PSE[] = new int[heights.length];
        int NSE[] = new int[heights.length];

        for(int i=0;i<heights.length;i++){
            while(!st.isEmpty() && heights[i]<=heights[st.peek()]){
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
        for(int i=heights.length-1;i>=0;i--){
            while(!st2.isEmpty() && heights[i]<=heights[st2.peek()]){
                st2.pop();
            }
            if(st2.isEmpty()){
                NSE[i] = heights.length;
            }
            else{
                NSE[i] = st2.peek();
            }
            st2.push(i);
        }

        for(int i=0;i<heights.length;i++){
            maxRect = Math.max(maxRect,heights[i]*(NSE[i]-PSE[i]-1));
        }
        return (int) maxRect;
    }
}
