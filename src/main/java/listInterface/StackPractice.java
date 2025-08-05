package listInterface;

import java.util.Stack;

public class StackPractice {

    public static void main(String[] args){
        Stack s=new Stack();
        s.push("Hello");
        s.push("Java");

        System.out.println(s);
        System.out.println( s.peek());
        System.out.println( s.pop());
        System.out.println(s);

        s.push("Programming");
        s.set(1,"Java");
        System.out.println(s.search("Hello"));
        System.out.println(s);
    }
}
