package JavaPart3;

import java.util.HashMap; // Importing HashMap class for key-value storage
import java.util.Hashtable;
import java.util.Iterator; // Importing Iterator for traversing HashMap entries
import java.util.Map; // Importing Map interface, which HashMap implements
import java.util.Map.Entry; // Importing Entry interface for accessing key-value pairs
import java.util.Set; // Importing Set interface for handling unique keys

/**
 * This class demonstrates various operations on HashMap in Java.
 * Q. HashMap table- pass the table to set collection?
 * A **HashMap** is a part of the Java Collections Framework that implements the **Map** interface.
 * It stores **key-value pairs** where:
 * - Keys are unique.
 * - Values may be duplicate.
 * - It does **not** maintain insertion order.
 * - Allows **one null key** and multiple **null values**.
 * - Uses **hashing** for fast retrieval of values.
 */
/**
 * Example demonstrating the usage of a Hashtable in Java.
 * 
 * - This Hashtable stores Integer keys and String values.
 * - It ensures thread-safety through synchronization.
 * - Keys and values cannot be null.
 */
public class HashMap1 {

    /**
     * The main method serves as the entry point of the Java application.
     * It demonstrates how to:
     * - Create a HashMap
     * - Perform insert, update, delete, and search operations
     * - Iterate over entries using Iterator
     */
    public static void main(String[] args) {
    	
    	 // Creating a Hashtable with Integer keys and String values
    	       // Hashtable<Integer, String> HT = new Hashtable<Integer, String>();
    	

        // Creating a HashMap with Integer keys and String values
        HashMap<Integer, String> HM = new HashMap<Integer, String>();

        // Adding key-value pairs to the HashMap using put()
        HM.put(0, "Hello");
        HM.put(1, "Good Morning");
        HM.put(2, "Good Afternoon");
        HM.put(3, "Good Evening");
        HM.put(4, "Good Night");
        HM.put(5, "Hello"); // Duplicate value is allowed, but duplicate keys are not
        HM.put(0, "Hello"); // Replaces existing value for key 0

        // Printing the HashMap (Output order is unpredictable)
        System.out.println(HM);

        // Checking if a specific key exists using containsKey()
        System.out.println(HM.containsKey(0)); // Output: true (key exists)

        // Checking if a specific value exists using containsValue()
        System.out.println(HM.containsValue("Good Morning")); // Output: true (value exists)

        // Retrieving a value using get() method
        System.out.println(HM.get(2)); // Output: "Good Afternoon" (value mapped to key 2)

        // Checking if the HashMap is empty using isEmpty()
        System.out.println(HM.isEmpty()); // Output: false (since elements exist)

        // Replacing the value for key 5 using replace()
        HM.replace(5, "Bye");
        System.out.println(HM); // Updated HashMap with "Bye" replacing "Hello" for key 5

        // Removing an entry using remove()
        HM.remove(5);
        System.out.println(HM); // Output: HashMap after removing key 5

        // Printing the size of the HashMap
        System.out.println(HM.size()); // Output: Total number of key-value pairs in HashMap

        // Using entrySet() to retrieve all key-value pairs as a Set
        Set<Entry<Integer, String>> st = HM.entrySet();

        // Creating an Iterator to traverse the HashMap entries
        Iterator<Entry<Integer, String>> it = st.iterator();

        // Printing the first entry using next()
        System.out.println(it.next());

        // Iterating over remaining entries using while loop with hasNext()
        while (it.hasNext()) {
            Entry<Integer, String> mp = it.next(); // Fetching next entry
            System.out.println(mp.getKey()); // Printing the key
            System.out.println(mp.getValue()); // Printing the value
        }
    }
}