package cursor;

import java.util.*;

public class cursorPractice {
    public static void main(String[] args) {

        // Enumeration
        Vector<String> v = new Vector<>();
        v.add("Java");
        v.add("Python");

        Enumeration<String> e = v.elements();
        while (e.hasMoreElements()) {
            System.out.println(e.nextElement());
        }
  System.out.println("------------------------------------------------");
        //Iterator
        List<String> list = new ArrayList<>(List.of("Apple", "Banana", "Orange"));
        Iterator<String> itr = list.iterator();
        while (itr.hasNext()) {
            String fruit = itr.next();
            if (fruit.equals("Banana")) {
                itr.remove();
            }
            System.out.println(fruit);
        }
        System.out.println(list);

        System.out.println("------------------------------------------------");

        //ListIterator
        List<String> list2 = new ArrayList<>(List.of("A", "B", "C"));
        ListIterator<String> lit = list2.listIterator();
        while (lit.hasNext()) {
            String val = lit.next();
            if (val.equals("B")) {
                lit.set("Beta");
                lit.add("Between");
            }
        }
        System.out.println(list2);

    }
}
