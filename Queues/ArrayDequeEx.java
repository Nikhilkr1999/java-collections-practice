import java.util.*;

public class ArrayDequeEx {

    public static void main(String[] args) {
        Deque<Integer> dq = new ArrayDeque<>();
        dq.addFirst(1);
        dq.addFirst(2);
        dq.addFirst(3);
        dq.addFirst(4);
        dq.addFirst(5);
        dq.addLast(1);
        dq.addLast(2);
        dq.addLast(3);
        dq.addLast(4);
        dq.addLast(5);
        //check size of it
        System.out.println(dq.size());
        //print all
        for(int a : dq){
            System.out.println(a);
        }
        dq.removeFirst();
        dq.removeLast();
        int first = dq.getFirst();
        System.out.println(first);
    }
}