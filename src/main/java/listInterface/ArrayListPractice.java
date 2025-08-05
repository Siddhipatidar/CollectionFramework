package listInterface;

import java.util.*;


public class ArrayListPractice {
    public static void main(String[] args){
        ArrayList<Integer> al=new ArrayList<>();
        ArrayList<Integer> al1=new ArrayList<>();
        al1.add(10);
        al1.add(20);
        al1.add(30);

        al.add(10);
        al.add(20);
        al.add(30);

        al.add(1,40);

        al.addAll(al1);

       boolean isContains= al.contains(40);
        System.out.println(isContains);

        System.out.println(al);

        int ele=al.get(1);
        System.out.println(ele);
        int p=al.indexOf(20);
        System.out.println(p);

        boolean isEmpty=al.isEmpty();
        System.out.println(isEmpty);

        al.remove(1);
        al.set(3,40);
        int length=al.size();
        System.out.println(al);
        System.out.println(length);

//---------------------------------------------------------------------------

        List<String> names = new ArrayList<>(Arrays.asList("Alice", "Bob", "Alice", "Tom"));
        List<String> unique = new ArrayList<>(new LinkedHashSet<>(names));
        System.out.println(unique);

        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");

        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            String element = iterator.next();
            System.out.println(element);
        }
    }

}
