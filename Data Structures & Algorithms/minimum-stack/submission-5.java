class MinStack {

    Deque<Integer> stack;
    Deque<Integer> mins;
    public MinStack() {
        stack =  new ArrayDeque<>();
        mins = new ArrayDeque<>();
    }
    
    public void push(int val) {
        stack.push(val);

        if(mins.isEmpty() || val <= mins.peek())
        {
            mins.push(val);
        }
    }
    
    public void pop() {
        // System.out.println(stack.peek());
        // System.out.println(mins.peek());

        if(stack.peek().equals(mins.peek()))
        {
            // System.out.println(stack.peek());
            mins.pop();
        }

        stack.pop();
    }
    
    public int top() {
        return stack.peek();
    }
    
    public int getMin() {
        return mins.peek();
    }
}
