import java.util.*;
public class HashSetEx {

    public static void main(String[] args) {
        Set<Integer> hSet = new HashSet<>();
        hSet.add(1);
        hSet.add(12);
        hSet.add(3);
        hSet.add(3);
        //print the size
        System.out.println(hSet.size());
        //delete element
        System.out.println(hSet.remove(12));
        System.out.println("after deleted element");
        //now you can print the all value;
        for(int val : hSet) System.out.println(val);
    
    }
}