package JavaOOPs;

/**
 * The OverloadOverride2 class demonstrates calling overloaded methods from another class.
 * 
 * - Overloading: Multiple methods with the same name but different parameters.
 * - This class contains an instance method and invokes overloaded methods from another class.
 *
 * Author: Aashish Yadav
 */
public class OverloadOverride2 {

    /**
     * Overloaded method that accepts an integer parameter.
     * Prints the integer value provided.
     *
     * @param a Integer value to be printed
     */
    public void method1(int a) {
        System.out.println(a);
    }

    /**
     * The main method serves as the entry point for execution.
     * It creates objects and calls overloaded methods from another class.
     *
     * @param args Command-line arguments (not used in this program)
     */
    public static void main(String[] args) {

        // Create an instance of OverloadOverride2 to call its method
        OverloadOverride2 a = new OverloadOverride2();

        // Create an instance of OverloadOverride1 to call its overloaded methods
        OverloadOverride1 b = new OverloadOverride1();

        // Call overloaded method from OverloadOverride2
        a.method1(10);

        // Call different overloaded methods from OverloadOverride1
        b.method1("Aashish");
        b.method1(5);
        b.method1(1, 2);
    }
}