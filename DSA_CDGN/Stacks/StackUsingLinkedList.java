package Stacks;

public class StackUsingLinkedList {

    // Node structure for the linked list
    private static class Node {
        int val;
        Node next;

        Node(int val) {
            this.val = val;
            this.next = null;
        }
    }

    private Node top; // Points to the top element of the stack
    private int size; // Keeps track of stack size

    public StackUsingLinkedList() {
        this.top = null;
        this.size = 0;
    }

    // ===== Push Operation =====
    // Adds an element to the top of the stack
    public void push(int value) {
        Node newNode = new Node(value);
        newNode.next = top; // Link the new node to the current top
        top = newNode;      // Move top to point to the new node
        size++;
    }

    // ===== Pop Operation =====
    // Removes and returns the top element of the stack
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow! Stack is empty.");
            return -1; // Standard error sentinel value
        }
        int poppedValue = top.val;
        top = top.next; // Move top to the next node
        size--;
        return poppedValue;
    }

    // ===== Peek Operation =====
    // Returns the top element without removing it
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return -1;
        }
        return top.val;
    }

    // ===== Utility Methods =====
    public boolean isEmpty() {
        return top == null;
    }

    public int getSize() {
        return size;
    }

    // Traverses and prints the stack from top to bottom
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        Node temp = top;
        System.out.print("Stack (Top -> Bottom): ");
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // ===== Main Method to Test =====
    public static void main(String[] args) {
        StackUsingLinkedList stack = new StackUsingLinkedList();

        System.out.println("--- Pushing Elements ---");
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display(); // Expected: 30 20 10

        System.out.println("\nTop element (Peek): " + stack.peek()); // Expected: 30
        System.out.println("Stack size: " + stack.getSize()); // Expected: 3

        System.out.println("\n--- Popping Elements ---");
        System.out.println("Popped: " + stack.pop()); // Expected: 30
        System.out.println("Popped: " + stack.pop()); // Expected: 20
        stack.display(); // Expected: 10

        System.out.println("\nIs stack empty? " + stack.isEmpty()); // Expected: false
        
        System.out.println("Popped: " + stack.pop()); // Expected: 10
        System.out.println("Is stack empty now? " + stack.isEmpty()); // Expected: true
    }
}
