class MinStack {

    List<Integer> stack, minArray;
    int minValue, minIndex;
    public MinStack() {
        stack = new ArrayList<>();
        minArray = new ArrayList<>();
        minValue = Integer.MAX_VALUE;
        minIndex = 0;
    }
    
    public void push(int val) {
        minValue = Math.min(minValue, val);
        stack.add(val);
        if (minIndex < minArray.size()) {
            minArray.set(minIndex, minValue);
        } else {
            minArray.add(minValue);
        }
        minIndex++;
    }
    
    public void pop() {
        stack.removeLast();
        minIndex--;
        if (minIndex == 0) {
            minValue = Integer.MAX_VALUE;
        } else {
            minValue = getMin();
        }
    }
    
    public int top() {
        return stack.getLast();
    }
    
    public int getMin() {
        return minArray.get(minIndex - 1);
    }
}
