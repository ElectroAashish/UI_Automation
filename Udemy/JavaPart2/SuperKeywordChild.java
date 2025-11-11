package JavaPart2;

/**
 * SuperKeywordChild Class
 * 
 * This program demonstrates the concept of inheritance in Java, along with the use of the 'super' keyword.
 * The 'super' keyword is used to refer to the parent class's constructor, methods, or variables.
 * 
 * Author: Aashish
 * Date: 10-Apr-2025
 */

public class SuperKeywordChild extends SuperKeywordParent {

    // Instance variable declared in the child class
    String name = "Child Variable"; // Definition: This variable belongs to the child class.

    /**
     * Constructor for SuperKeywordChild
     * 
     * Definition: A constructor is a special method that initializes an object when it is created.
     * Purpose: This constructor prints a message indicating its execution.
     */
    public SuperKeywordChild() {
        System.out.println("Constructor for Child class");
    }

    /**
     * Overridden Method
     * 
     * Definition: This method overrides the method in the parent class and adds additional functionality.
     * Purpose: It demonstrates the use of the 'super' keyword to access the parent class's variable and method.
     */
    public void method() {
        System.out.println(super.name); // Using 'super' to access the parent class's variable
        super.method(); // Calling the parent class's method using 'super'
        System.out.println("Method in Child class");
    }

    /**
     * Main Method
     * 
     * Definition: The entry point of the program where execution begins.
     * Purpose: Creates an object of the child class, calls the overridden method, and prints the variable value.
     */
    public static void main(String[] args) {

        // Creating an instance of the child class, which invokes its constructor
        SuperKeywordChild c = new SuperKeywordChild();

        // Printing the value of the child class's variable
        System.out.println(c.name);

        // Calling the overridden method, which uses the 'super' keyword
        c.method();
    }
}