import java.util.*;
public class HashMapEx {

    public static void main(String[] args) {
        Map<Integer, String> map = new HashMap<>();
        map.put(101, "Nikhil");
        map.put(105, "Rajesh");
        map.put(100, "Vikash");
        //print map data
        for(Map.Entry<Integer,String> entry : map.entrySet()){
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

    }
}