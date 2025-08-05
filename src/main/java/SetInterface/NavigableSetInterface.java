package SetInterface;

import java.util.*;

public class NavigableSetInterface {
    public static void main(String[] args) {
        NavigableSet<Integer> navSet = new TreeSet<>();

        navSet.addAll(Arrays.asList(10, 20, 30, 40, 50));

        System.out.println("Original Set: " + navSet);
        System.out.println("Lower than 30: " + navSet.lower(30));
        System.out.println("Floor of 30: " + navSet.floor(30));
        System.out.println("Ceiling of 25: " + navSet.ceiling(25));
        System.out.println("Higher than 30: " + navSet.higher(30));

        System.out.println("Descending Set: " + navSet.descendingSet());

        NavigableSet<Integer> subSet = navSet.subSet(20, true, 40, false);
        System.out.println("SubSet(20 to 40): " + subSet);
    }
}
