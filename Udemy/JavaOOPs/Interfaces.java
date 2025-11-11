package JavaOOPs;

/**
 * This class demonstrates the concept of Java Interfaces.
 * It implements two interfaces: Interfaces1 and Interfaces2.
 * 
 * The class defines methods corresponding to each interface 
 * and provides implementations for them.
 */
public class Interfaces implements Interfaces1, Interfaces2 {

    /**
     * The main method serves as the entry point for the program.
     * It creates instances of the class using both interface references 
     * and a direct instance of the class itself.
     *
     * @param args command-line arguments (not used in this program)
     */
    public static void main(String[] args) {
        
        // Creating an instance using the Interfaces1 reference
        Interfaces1 a = new Interfaces();
        a.Aashish();
        a.Akhilendra();
        a.Sourabh();
        a.Monika();
        
        // Creating an instance using the Interfaces class directly
        Interfaces b = new Interfaces();
        b.Aashish1();
        
        // Creating an instance using the Interfaces2 reference
        Interfaces2 c = new Interfaces();
        c.Aashish2();
    }

    // Implementation of Interfaces1 methods

    /**
     * Prints a message indicating the execution of Aashish method.
     */
    @Override
    public void Aashish() {
        System.out.println("Aashish Yadav Method");
    }

    /**
     * Prints a message indicating the execution of Monika method.
     */
    @Override
    public void Monika() {
        System.out.println("Monika Yadav Method");
    }

    /**
     * Prints a message indicating the execution of Sourabh method.
     */
    @Override
    public void Sourabh() {
        System.out.println("Sourabh Yadav Method");
    }

    /**
     * Prints a message indicating the execution of Akhilendra method.
     */
    @Override
    public void Akhilendra() {
        System.out.println("Akhilendra Yadav Method");
    }

    // Additional method not part of the interfaces

    /**
     * Prints a message indicating the execution of Aashish1 method.
     * This method is unique to the Interfaces class.
     */
    public void Aashish1() {
        System.out.println("Aashish1 Yadav Method");
    }

    // Implementation of Interfaces2 methods

    /**
     * Prints a message indicating the execution of Aashish2 method.
     */
    @Override
    public void Aashish2() {
        System.out.println("Aashish2 Yadav Method");
    }
}