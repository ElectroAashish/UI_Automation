package JavaPart2;

/**
 * Constructor Class
 * 
 * This program demonstrates constructor overloading in Java. 
 * A constructor is a special method that initializes an object at the time of creation.
 * Multiple constructors can be defined with different parameters, a concept known as 
 * constructor overloading.
 * 
 * Author: Aashish
 * Date: 10-Apr-2025
 */

public class Constructor {

    /**
     * Default Constructor
     * 
     * Definition: A constructor that does not accept any parameters.
     * Purpose: Used when we want to initialize an object without passing any arguments.
     */
    public Constructor() {
        System.out.println("I am a default constructor");
    }

    /**
     * Parameterized Constructor (Integer Parameters)
     * 
     * Definition: A constructor that accepts integer arguments.
     * Purpose: Used when we want to initialize an object with integer values.
     * @param a First integer parameter
     * @param b Second integer parameter
     */
    public Constructor(int a, int b) {
        System.out.println("I am a parameterized (int) constructor");
    }

    /**
     * Parameterized Constructor (String Parameter)
     * 
     * Definition: A constructor that accepts a string argument.
     * Purpose: Used when we want to initialize an object using a string value.
     * @param c String parameter
     */
    public Constructor(String c) {
        System.out.println("I am a parameterized (String) constructor");
    }

    /**
     * Regular Method
     * 
     * Definition: A method is a block of code that performs an operation and must be explicitly called.
     * Purpose: Used for executing tasks after an object is created.
     */
    public void method() {
        System.out.println("I am a method");
    }

    /**
     * Main Method
     * 
     * Definition: The entry point of the program. Execution starts here.
     * Purpose: Creates multiple objects of the class, each invoking a different constructor.
     */
    public static void main(String[] args) {

        // Creating an instance of the class using the default constructor
        Constructor obj = new Constructor();

        // Creating an instance using the integer parameterized constructor
        Constructor obj1 = new Constructor(1, 2);

        // Creating an instance using the string parameterized constructor
        Constructor obj2 = new Constructor("Aashish");

        // Calling the method explicitly using the objects
        obj.method();
        obj1.method();
        obj2.method();
    }
}