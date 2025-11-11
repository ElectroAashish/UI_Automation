package JavaPart3;

import java.util.ArrayList; // Importing Java's built-in ArrayList class from java.util package

/**
 * This class demonstrates various operations on Java's ArrayList.
 * It covers basic methods like adding, removing, clearing, checking existence, and retrieving iterator.
 * 
 * The ArrayList class:
 * - ArrayList is a resizable array implementation of the List interface.
 * - Unlike arrays, it can dynamically resize itself when elements are added or removed.
 * - It allows fast random access and flexible manipulation of elements.
 */
public class ArrayList1 { 

    /**
     * The main method serves as the entry point of the Java application.
     * It performs multiple operations on an ArrayList and demonstrates its functionality.
     */
    public static void main(String[] args) {

        // Declaring and initializing an ArrayList of String type
        ArrayList<String> obj = new ArrayList<String>();

        // Adding a single element to the list
        obj.add("Aashish");  
        System.out.println(obj); // Prints: [Aashish]

        // Clearing all elements from the list
        obj.clear();  
        System.out.println(obj); // Prints: [] (empty list)

        // Adding multiple elements
        obj.add("Aashish");
        obj.add("Monika");

        // Adding an element at index 2 (third position)
        obj.add(2, "A"); 
        System.out.println(obj); // Prints: [Aashish, Monika, A]

        // Checking if the list contains a specific value
        System.out.println(obj.contains("Testing"));  // False (list does not contain "Testing")
        System.out.println(obj.contains(obj.get(0))); // True (First element "Aashish" exists)

        // Checking if the list is empty
        System.out.println(obj.isEmpty()); // False (list is not empty)


        // Printing the size of the list (total number of elements)
        System.out.println(obj.size()); // Prints: 3

        // Removing an element by index (removes element at position 2)
        obj.remove(2); 
        System.out.println(obj); // Prints: [Aashish, Monika] (removes "A")
    }
}