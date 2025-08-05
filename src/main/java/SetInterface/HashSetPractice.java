package SetInterface;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetPractice {

    public static void main(String[] args){
        HashSet<Integer> hs=new HashSet<>();

        hs.add(1);
        hs.add(2);
        hs.add(3);
        hs.add(4);

        System.out.println(hs);

        if(hs.contains(3)){
            System.out.println("Set contains 3");
        }
        hs.remove(4);
        if(!hs.contains(4)){
            System.out.println("Removed 4 ");
        }
        if(!hs.isEmpty()){
            System.out.println("Set is not Empty");
        }

        System.out.println("Size of set: "+ hs.size());

        Iterator it=hs.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }

        //-----------------------------------------------------------------------

        Set<Student> set = new HashSet<>();
        Student s = new Student("John");
        set.add(s);

        s.name = "Mike";

        System.out.println(set.contains(s)); //false

    }
}
class  Student {
    String name;

    Student(String name) {
        this.name = name;
    }

    public int hashCode() {
        return name.hashCode();
    }

    public boolean equals(Object o) {
        return o instanceof Student && this.name.equals(((Student) o).name);
    }
}