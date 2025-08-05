import java.util.LinkedList;

public class LinkedListPractice {

    public static void main(String[] args){
        LinkedList l=new LinkedList<>();
        l.add("One");
        l.add("Two");
        l.addFirst("Three");
        l.addLast("Four");
        l.add("Five");

        System.out.println(l);

        l.remove("Three");
        l.remove(2);
        l.removeFirst();
        l.removeLast();


        System.out.println(l);

        l.set(0,"One");
        System.out.println(l);

        System.out.println("The size of the linked list is: " + l.size());


    }
}
