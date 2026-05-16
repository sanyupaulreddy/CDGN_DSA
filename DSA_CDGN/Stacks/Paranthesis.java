package Stacks;
import java.util.Stack;

class Paranthesis {
    public static void main(String[] args) {
        String brackets = "{(){}[]}";
        Stack<Character> stack = new Stack<>();
        boolean isSame = true;
        
        for (int i = 0; i < brackets.length(); i++) {
            char current = brackets.charAt(i); 
            
            if (current == '(' || current == '{' || current == '[') {
                stack.push(current); 
            } 
            else {
                if (stack.isEmpty()) {
                    isSame = false;
                    break; 
                }
                
                char top = stack.peek();
                if ((current == ')' && top == '(') || 
                    (current == '}' && top == '{') || 
                    (current == ']' && top == '[')) {
                    stack.pop(); 
                } else {
                    isSame = false; 
                    break; 
                }
            }
        }
        
        if (!stack.isEmpty()) {
            isSame = false;
        }
        
        if (isSame == false) {
            System.out.println("Not matched");
        } else {
            System.out.println("Matched");
        }
    }
}