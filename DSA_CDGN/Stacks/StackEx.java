package Stacks;

import java.util.Stack;

class StackEx{
    public static void main(String[] args) {
        Stack st=new Stack();
        st.add(67);
        st.push(56);
        st.push(35);
        st.push(63);
        st.push(32);
        st.push(90);
        st.push(12);
        System.out.println(st);
        System.out.println(st.peek());
        System.out.println(st.search(12));
        System.out.println(st.isEmpty());
        st.pop();
        System.out.println(st.peek());

    }
}