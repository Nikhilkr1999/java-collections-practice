import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueueEx {
    public static void main(String[] arg){
        Queue<String> queue = new PriorityQueue<>();
        queue.add("Nikhil");
        queue.add("Rajesh");
        queue.add("Suresh");
        //check the fromt what element is present it?
        System.out.println(queue.element());
        //check the "Nikhil is there or not"?
        System.out.println(queue.contains("Nikhil"));
        //remove the first elemt 
        queue.remove();
        System.out.println(queue.element());
        //check the size of the element
        System.out.println(queue.size());
    }
}