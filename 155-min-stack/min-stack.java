class MinStack {
     Stack<HashMap<Integer,Integer>> st;
    public MinStack() {
        st = new Stack<>();
    }
    
    public void push(int value) {
        HashMap<Integer,Integer> map = new HashMap<>();
        if(st.isEmpty()){
            map.put(value,value);
            st.push(map);
            return;
        }
        int min = value;
        int prev = st.peek().get(st.peek().keySet().iterator().next());
        min = Math.min(value,prev);
        map.put(value,min);
        st.push(map);
    }
    
    public void pop() {
        if(st.isEmpty()) return;
        st.pop();
    }
    
    public int top() {
        return st.peek().keySet().iterator().next();
    }
    
    public int getMin() {
        return st.peek().values().iterator().next();
    }
}

/**
 * Your MinStack object will be instantiated and called as such:
 * MinStack obj = new MinStack();
 * obj.push(value);
 * obj.pop();
 * int param_3 = obj.top();
 * int param_4 = obj.getMin();
 */