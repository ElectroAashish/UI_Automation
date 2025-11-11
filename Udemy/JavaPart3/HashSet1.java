package JavaPart3;

import java.util.HashSet; // Importing HashSet class from java.util package
import java.util.Iterator; // Importing Iterator for traversing the HashSet

/**
 * This class demonstrates the usage of HashSet in Java.
 * HashSet is part of the Java Collections Framework and is used to store unique elements only.
 * 
 * Characteristics of HashSet:
 * - **Does not allow duplicate elements**: If an element is already present, it is ignored.
 * - **Unordered Collection**: HashSet does not maintain insertion order.
 * - **Uses Hashing**: It stores elements using a hashing mechanism for quick access.
 * - **Supports Iteration**: Provides methods like `iterator()` for element traversal.
 */
public class HashSet1 {

    /**
     * The main method serves as the entry point of the Java application.
     * It demonstrates adding elements to a HashSet, checking its size, and iterating through it.
     */
    public static void main(String[] args) {

        // Creating a HashSet to store unique Strings
        HashSet<String> obj = new HashSet<String>();

        // Adding elements to the HashSet
        obj.add("Aashish");
        obj.add("Monika");
        obj.add("A");
        obj.add("B");
        obj.add("C");
        obj.add("D");

        // Attempting to add duplicate values - HashSet ignores duplicates
        obj.add("Monika"); // Ignored
        obj.add("Monika"); // Ignored
        obj.add("Aashish"); // Ignored
        obj.add("Aashish"); // Ignored
        obj.add("Aashish"); // Ignored

        // Printing the HashSet (Elements appear in an **unordered** manner)
        System.out.println(obj); // Output: Order may vary, but only unique elements are retained

        // Printing the number of unique elements in the HashSet
        System.out.println("Size of HashSet: " + obj.size()); // Output: Unique element count

        // Creating an Iterator to traverse the HashSet
        Iterator<String> obj2 = obj.iterator();

        // Retrieving the first two elements using next()
        System.out.println(obj2.next() + ": - printed using next()");
        System.out.println(obj2.next() + ": - printed using next()");

        // Using a while loop with hasNext() to iterate over remaining elements
        while (obj2.hasNext()) {
            System.out.println(obj2.next() + ": - printed using while loop hasNext()");
        }
    }
}