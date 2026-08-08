//Linked has set example where order will be maintaind
import java.util.*;
public class LinkedHashSetEx {

    public static void main(String[] args) {
        Set<Integer> set = new LinkedHashSet<>();
        set.add(2);
        set.add(1);
        set.add(4);
        for(int val : set) System.out.println(val);
        System.out.println("After removing the data");
        set.remove(1);
        for(int val : set) System.out.println(val);
    }
}