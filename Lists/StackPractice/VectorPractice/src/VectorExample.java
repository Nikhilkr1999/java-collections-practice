import java.util.Vector;

public class VectorExample {
    public static void  main(String[] args){
        Vector<Integer> v = new Vector<>();
        //adding element on vector
        v.add(1);
        v.add(2);
        v.add(3);
        v.add(4);
        v.add(5);
        //Printing the element of vector
        for(int val : v) System.out.println(val);
        //get element on particulaur index
        System.out.println(v.get(4));
        
    }
}