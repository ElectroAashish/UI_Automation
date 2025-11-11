package JavaPart2;

/**
 * StaticAndVariables class demonstrates the concepts of instance variables, static variables, 
 * constructors, and methods (both static and non-static) in Java.
 */
public class StaticAndVariables {

    // Instance variables (unique to each object)
    String name;
    int number;
    String city;
    
    // Instance variable with a default value
    int a = 1;
    
    // Static variable (shared across all instances of the class)
    static int b = 2;

    /**
     * Constructor to initialize instance variables and demonstrate variable manipulation.
     * 
     * @param name   The name associated with the instance.
     * @param number A numeric identifier.
     * @param city   The city associated with the instance.
     * @param a      A local variable that initializes 'a' within the object.
     */
    StaticAndVariables(String name, int number, String city, int a) {
        this.name = name;
        this.number = number;
        this.city = city;
        
        // Assigning local parameter 'a' to the instance variable
        System.out.println(this.a = a);
        
        // Incrementing 'a', but this affects only the local copy, not the instance variable
        a++; 
        System.out.println(this.a); // Prints the instance variable, which remains unchanged
    }

    /**
     * Non-static method demonstrating access to both instance and static variables.
     */
    public void NonStaticMethod() {
        // Can access both instance and static variables
        System.out.println(b);
        System.out.println(a);
    }

    /**
     * Static method demonstrating access only to static variables.
     * Static methods belong to the class and cannot access instance variables directly.
     */
    public static void StaticMethod() {
        System.out.println(b);
        
        // The following line is commented out because static methods cannot access instance variables directly
        // System.out.println(a); 
    }

    /**
     * Main method to demonstrate object creation, instance initialization, and method calls.
     */
    public static void main(String[] args) {

        // Creating first object
        StaticAndVariables obj = new StaticAndVariables("Aashish", 913145, "Indore", 5);
        System.out.println(obj.name);
        System.out.println(obj.number);
        System.out.println(obj.city);

        // Creating second object
        StaticAndVariables obj1 = new StaticAndVariables("Monika", 813145, "Indore", 5);
        System.out.println(obj1.name);
        System.out.println(obj1.number);
        System.out.println(obj1.city);

        // Instance variable 'a' specific to each object
        System.out.println(obj1.a); 

        // Static variable 'b' is shared across instances
        System.out.println(b); 

        // Demonstrates that 'a' is an instance variable (not shared)
        System.out.println(obj.a); 

        // Calling non-static method using an object
        obj.NonStaticMethod();

        // Calling static method using class name
        StaticAndVariables.StaticMethod();

        // Accessing static variable using class name (preferred approach)
        System.out.println(StaticAndVariables.b); 
    }
}