class MinStack {
    private Stack<Integer> mst;
    private Stack<Integer> min;

    public MinStack() {
        mst = new Stack<>();
        min = new Stack<>();
    }
    
    public void push(int value) {
        if (min.isEmpty() || value <= min.peek()) {
            min.push(value);
        }
        mst.push(value);
    }
    
    public void pop() {
        if (min.peek().equals(mst.peek())) {
            min.pop();
        }
        mst.pop();
    }
    
    public int top() {
        return mst.peek();
    }
    
    public int getMin() {
        return min.peek();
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