class StockSpanner {
    Stack<Integer> st;
    ArrayList<Integer> al;
    public StockSpanner() {
        st = new Stack<>();
        al = new ArrayList<>();
    }
    
    public int next(int price) {
        al.add(price);
        int idx = al.size()-1;
        while(!st.isEmpty() && al.get(st.peek())<=price){
            st.pop();
        }
        int span = 0;
        if(st.isEmpty()){
            span = idx+1;
        }
        else{
            span = idx-st.peek();
        }
        st.push(idx);
        return span;
        }
    }

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */