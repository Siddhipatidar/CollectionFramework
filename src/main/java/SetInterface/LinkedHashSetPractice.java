package SetInterface;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetPractice {

    public static void main(String[] args){
        LinkedHashSet<Integer> lsh=new LinkedHashSet<>();

        lsh.add(10);
        lsh.add(20);
        lsh.add(30);
        lsh.add(40);
        System.out.println(lsh);

        lsh.remove(20);
        System.out.println(lsh);

        Iterator itr = lsh.iterator();

        while (itr.hasNext())
            System.out.println(itr.next());

         System.out.println("Size of set is: "+lsh.size());
    }
}
