import java.util.Set;
import java.util.TreeSet;
public class TreeSetEx {

    public static void main(String[] args) {
        Set<Integer> set = new TreeSet<>();
        set.add(4);
        set.add(2);
        set.add(1);
        System.out.println("printing the data");
        for(int val : set){
            System.out.println(val);
        }
        set.remove(1);
        System.out.println("After deleted val");
        for(int val : set){
            System.out.println(val);
        }
    }
}
