package MapInterface;

import java.util.HashMap;
import java.util.Map;

public class HashMapPractice {

    public static void main(String[] args){
        HashMap<Integer,String> map=new HashMap<>();
         map.put(1,"Siddhi");
         map.put(2,"Riya");
         map.put(3,"Sakshi");

         System.out.println(map);

         map.put(2,"Palak");
        System.out.println(map);
        map.remove(2);
        System.out.println(map);

        for(Map.Entry<Integer,String> mp:map.entrySet()){
            System.out.println("Key: "+mp.getKey()+" Value : "+mp.getValue());
        }

        System.out.println(map.put(3,"Neha"));
        map.put(2,"Neha");
        System.out.println(map);

        System.out.println(map.get(2));
        if(map.containsKey(2)){
            System.out.println("Contains");
        }
        System.out.println(map.keySet());
    }
}
