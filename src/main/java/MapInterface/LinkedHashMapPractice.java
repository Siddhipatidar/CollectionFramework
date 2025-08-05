package MapInterface;

import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedHashMapPractice {

    public static void main(String[] args){
        LinkedHashMap<Integer,String> lhm=new LinkedHashMap<>();

        lhm.put(1,"One");
        lhm.put(2,"Two");
        lhm.put(3,"Three");
        lhm.put(4,"Four");
        lhm.put(5,"Five");
        lhm.put(6,"Six");

        for(Map.Entry<Integer,String> mp:lhm.entrySet()){
            System.out.println("Key: "+mp.getKey()+" Value: "+mp.getValue());
        }



    }
}
