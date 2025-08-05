package SetInterface;

import java.util.TreeSet;

public class TreeSetPractice {

    public static void main(String[] args){
        TreeSet<Integer> ts=new TreeSet<>();

        ts.add(10);
        ts.add(20);
        ts.add(30);
        ts.add(40);
        ts.add(50);

        System.out.println(ts);
        System.out.println(ts.ceiling(30));
        System.out.println(ts.floor(22));
        if(ts.contains(50)){
            System.out.println("Contains 50");
        }

        System.out.println(ts.first());
        System.out.println(ts.last());

        ts.removeLast();
        System.out.println(ts);

        System.out.println(ts.higher(30));
    }
}
