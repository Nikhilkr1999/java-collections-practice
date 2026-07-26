import  java.util.*;

//This is the example for LinkedList, Practice on LBMS.

public class LinkedListExample{
    public static void main(String[] args){
        LinkedList<String> books = new LinkedList<>();
        //added all books in books
        books.add("Java Programming");
        books.add("Python Basics");
        books.add("Data Structure");
        books.add("Spring Boot");
        books.add("SQL");

        //Read all book from books, using for each loop
        for(String data : books){
            System.out.println(data);
        }
        //Update
        books.set(2, "Advance Data Structure");
        System.out.println("****** After updating result ****");
        for(String data : books){
            System.out.println(data);
        }
        //Get firest element
        System.out.println("Getting first data " + books.getFirst());
        System.out.println("Get the current size " + books.size());
    }
}

/*Java Programming
Python Basics
Data Structures
Spring Boot
SQL Essentials*/