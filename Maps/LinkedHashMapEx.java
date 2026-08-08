import java.util.*;
public class LinkedHashMapEx {
    public static void main(String[] args) {
        Map<Integer, String> map = new LinkedHashMap<>();
        map.put(104, "Raju");
        map.put(101, "Vicky");
        map.put(100, "Nikhil");
        for(Map.Entry<Integer,String> entry : map.entrySet()){
            System.out.println(entry.getKey()+" "+ entry.getValue());
        }
    }
    
}