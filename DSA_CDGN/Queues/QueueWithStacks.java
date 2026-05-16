package Queues;
import java.util.Stack;

public class QueueWithStacks {
	
	Stack<Integer> input = new Stack();
	Stack<Integer> output = new Stack();
	
	public void enqueue(int val)
	{
		input.push(val);
	}
	
	public int peek()
	{
		if(output.isEmpty())
		{
			while(!input.isEmpty())
			{
				output.push(input.pop());
			}
		}
		return output.peek();
	}
	
	public int dequeue()
	{
		peek();
		return output.pop();
	}
	
	public boolean isEmpty()
	{
		return input.empty() && output.empty();
	}
	public static void main(String[] args) {
		
		QueueWithStacks qs= new QueueWithStacks();
		qs.enqueue(56);
		qs.enqueue(72);
		qs.enqueue(92);
		qs.enqueue(35);
		qs.enqueue(45);
		
		System.out.println("peek the eemnt :"+qs.peek());
		System.out.println("pop the eem :"+qs.dequeue());
		System.out.println("peek again :"+qs.peek());
	}
		

}