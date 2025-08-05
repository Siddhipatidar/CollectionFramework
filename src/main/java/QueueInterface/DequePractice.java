package QueueInterface;

import java.util.ArrayDeque;
import java.util.Deque;

public class DequePractice {

    public static void main(String[] args){
        Deque<String> dq=new ArrayDeque<>();

        dq.addFirst("Element C");
        dq.addFirst("Element B");
        dq.addFirst("Element A");

        System.out.println("Deque after adding to front: " + dq);

        dq.addLast("Element D");
        dq.addLast("Element E");

        System.out.println("Deque after adding to rear: " + dq);

        dq.removeFirst();
        System.out.println("Deque after removing from front: " + dq);

        dq.removeLast();
        System.out.println("Deque after removing from last: " + dq);

        dq.add("Element E");
        System.out.println("Deque after adding: " + dq);

        dq.remove();
        System.out.println("Deque after removing: " + dq);

        dq.removeLast();
        System.out.println("Deque after pop: " + dq);
    }
}
