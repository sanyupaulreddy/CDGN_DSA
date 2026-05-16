package Stacks;

import java.util.Stack;


public class StackOperations {
	
	//create two stacks
	Stack<Integer> stack= new Stack();
	Stack<Integer> minStack = new Stack();
	
	//pushing operation
	public void pushing(int val) {
		
		stack.push(val);//insert into min stack
		if(minStack.isEmpty() || val<=minStack.peek()) {
				minStack.push(val);
		}
	}
	//poping operation
    public void popping() {
    	
    
    	if(stack.peek().equals(minStack.peek())) {
    		
    		minStack.pop();
    	}
    	stack.pop();
    	}
    //public operation
    public int topEle() 
    {
    	return stack.peek();
    	}
    //get minim element
    public int getMin()
    {
    	return minStack.peek();
    	}
    public static void main(String[] args) {
    	
    	StackOperations gm= new StackOperations();
    	gm.pushing(5);
    	gm.pushing(-3);
    	gm.pushing(0);
    	gm.pushing(-2);
    	gm.pushing(4);
    	
    	System.out.println("top element :"+gm.topEle());
    	System.out.println("get minimum :"+gm.getMin());
    	gm.popping();
    	System.out.println("top elem :"+gm.topEle());
    	System.out.println("get minim :"+gm.getMin());
    }
}
