package JavaOOPs; 

/**
 * The Abstraction class demonstrates the concept of abstraction in Java.
 * It extends the Abstraction1 class and contains both concrete and abstract methods.
 * Abstract classes cannot be instantiated directly.
 * 
 * Note: This class contains an unresolved issue where an attempt is made to instantiate Abstraction1.
 * Ensure Abstraction1 is not an abstract class and has a valid constructor before instantiating.
 */
public abstract class Abstraction extends Abstraction1 { 

    /**
     * Main method - Entry point of the program.
     * Demonstrates method calling.
     * 
     * @param args Command-line arguments (not used in this example).
     */
    public static void main(String[] args) { 
        
        // Attempt to instantiate Abstraction1
        // Ensure Abstraction1 is not abstract before doing this
        Abstraction1 a = new Abstraction1();  
        
        // Calls method4() of Abstraction1 instance
        a.method4(); 
        
        // Calls static method method1() from this class
        method1(); 
        
        // Calls static method method5(), assuming it exists in parent class Abstraction1
        method5();  
    } 
    
    /**
     * Static method that prints a message.
     */
    public static void method1() { 
        System.out.println("method1"); 
    } 
    
    /**
     * Non-static method that prints a message.
     * This method can only be called on an instance of a concrete subclass.
     */
    public void method2() { 
        System.out.println("method2"); 
    } 
    
    /**
     * Non-static method that prints a message.
     * This method can only be called on an instance of a concrete subclass.
     */
    public void method3() { 
        System.out.println("method3"); 
    } 
    
    /**
     * Abstract method - must be implemented by a subclass.
     * Represents an abstract functionality that needs to be defined.
     */
    public abstract void method4(); 
}