package Stacks;

public class ArrayStack{
    int[] data;
    int top;

    public ArrayStack(int capacity){
        data=new int[capacity];
        top=-1;
    }
    public boolean isEmpty(){
        return top==-1;
    }
    public boolean isFull(){
        return top==data.length-1;
    }
    public void push(int value){
        if(isFull()){
            throw new RuntimeException("stack is underflow");
        }
        data[++top]=value;
    }
    public int peek(){
        if(isEmpty()){
            throw new RuntimeException("stack is underflow");
        }
        return data[top];
    }
    public int pop(){
        if(isEmpty()){
            System.out.println("Stack is empty");
        }
        return data[top--];
    }
    public int size(){
        return top+1;
    }
    public void display(){
        if(isEmpty()){
            System.out.println("Stack is Empty");
            return;
        }
        System.out.println("bottom------>top");
        for (int i = 0; i <=top; i++) {
            System.out.println(data[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        ArrayStack stack=new ArrayStack(5);
        stack.push(56);
        stack.push(22);
        stack.push(88);
        stack.push(11);

        stack.display();
        System.out.println("top element: "+stack.peek());
        stack.pop();
        System.out.println("top element: "+stack.peek());
        System.out.println("size: "+stack.size());
        System.out.println("is Stack is empty: "+stack.isEmpty());

    }
}
