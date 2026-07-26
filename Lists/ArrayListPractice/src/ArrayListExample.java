import java.util.ArrayList;

//CRUD Operation on ArrayList

public class ArrayListExample{
    public static  void  main(String [] args){
        ArrayList<String> fruits = new ArrayList<>();
        //add data
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Orange");
        for(int i = 0; i < fruits.size(); i++){
            System.out.println(fruits.get(i));
        }
        //Remove data
        System.out.println("Apple is no more");
        System.out.println(fruits.remove("Apple"));
        for(int i = 0; i < fruits.size(); i++){
            System.out.println(fruits.get(i));
        }
        //Update data
        fruits.set(0, "I am not was Apple");
        System.out.println("Updated");
        for(int i = 0; i < fruits.size(); i++){
            System.out.println(fruits.get(i));
        }

        //remove all data from the list
        fruits.clear();
        System.out.println("After removing data");
        for(int i = 0; i < fruits.size(); i++){
            System.out.println(fruits.get(i));
        }
    }
}
/* Here we have seen how to use the ArrayList
Like CRUD Operation on ArrayList.
* */