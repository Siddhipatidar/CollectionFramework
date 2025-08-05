package MapInterface;

import java.util.TreeMap;

public class TreeMapPractice {

    public static void main(String[] args){
        TreeMap<Integer,String> tm=new TreeMap<>();

        tm.put(1,"One");
        tm.put(2,"two");
        tm.put(3,"three");
        tm.put(4,"four");
        tm.put(5,"five");

        for(Integer key:tm.keySet()){
            System.out.println("Key: "+key+" Value: "+tm.get(key));
        }
        tm.remove(3);
        System.out.println(tm);

        if(tm.containsKey(4)){
            System.out.println("Contains Key");
        }

        System.out.println(tm.firstKey());
        System.out.println(tm.size());
    }
}
