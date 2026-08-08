import java.util.*;
public class TreeMapEx {

    public static void main(String[] args) {
        //data will be sorted
        Map<Integer, String> map = new TreeMap<>();
        map.put(103, "Raju");
        map.put(100, "Vinay");
        for(Map.Entry<Integer, String> entry : map.entrySet()){
            System.out.println(entry.getKey() +" "+ entry.getValue());
        }
    }
}