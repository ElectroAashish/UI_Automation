package JavaPart2;

/**
 * SuperKeywordParent Class
 * 
 * This program demonstrates the concept of inheritance in Java and the use of the 'super' keyword.
 * Inheritance allows a subclass to derive properties and behaviors from a parent class.
 * The 'super' keyword is used to refer to the superclass's variables, methods, and constructors.
 * 
 * Author: Aashish
 * Date: 10-Apr-2025
 */

public class SuperKeywordParent {

    // Instance variable declared in the parent class
    String name = "Parent Variable"; // Definition: This variable belongs to the parent class and can be inherited by subclasses.

    /**
     * Default Constructor
     * 
     * Definition: A constructor initializes an object when it is created.
     * Purpose: This constructor belongs to the parent class and prints a message when an object is instantiated.
     */
    public SuperKeywordParent() {
        System.out.println("Constructor for Parent class");
    }

    /**
     * Regular Method
     * 
     * Definition: A method is a block of code that performs a specific function.
     * Purpose: This method belongs to the parent class and prints a message when called.
     */
    public void method() {
        System.out.println("Method in Parent class");
    }

    /**
     * Main Method
     * 
     * Definition: The entry point of a Java program where execution begins.
     * Purpose: Currently empty but can be used to create instances of this class or its subclasses.
     */
    public static void main(String[] args) {
        // No implementation yet, but this is where the program would execute logic
    }
}