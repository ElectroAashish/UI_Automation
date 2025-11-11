package JavaPart2;

/**
 * Demonstrates the use of the 'this' keyword in Java.
 * The 'this' keyword refers to the current instance of the class.
 */
public class ThisKeywords {

    // Instance variable
    int a = 2;

    /**
     * Method demonstrating the 'this' keyword usage.
     * Local and instance variables have the same name, 'a'.
     * The 'this' keyword differentiates the instance variable from the local variable.
     */
    public void method() {
        // Local variable 'a' (declared within the method)
        int a = 3;

        // Printing the local variable 'a'
        System.out.println(a); 

        // Printing the instance variable 'a' using 'this'
        System.out.println(this.a); 

        // Printing the sum of local and instance variables
        System.out.println(a + this.a); 
    }

    /**
     * Constructor demonstrating 'this' keyword usage.
     * Local variable 'a' exists within the constructor scope.
     * The 'this' keyword differentiates the instance variable from the local variable.
     */
    public ThisKeywords() {
        int a = 3;

        // Printing the local variable 'a'
        System.out.println(a);

        // Printing the instance variable 'a' using 'this'
        System.out.println(this.a);

        // Printing the sum of local and instance variables
        System.out.println(a + this.a);
    }

    /**
     * Main method - Entry point of the program.
     * Creates an object of ThisKeywords and invokes the method.
     */
    public static void main(String[] args) {
        // Creating an instance of the class
        ThisKeywords o = new ThisKeywords();

        // Calling the method to demonstrate 'this' keyword usage
        o.method();

        // Printing the instance variable 'a' directly using the object
        System.out.println(o.a);
    }
}