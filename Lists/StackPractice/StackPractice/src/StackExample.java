import java.util.Stack;

public class StackExample {
    public static void  main(String[] args){
        Stack<Integer> stack = new Stack<>();
        //Inserting value in stack
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        //see on top value
        System.out.println(stack.peek());
        //pop element
        stack.pop();
        System.out.println("After pop top element is: "+stack.peek());

        //check the stack is empty or not
        System.out.println(stack.isEmpty());
    }
}