package JavaOOPs;

/**
 * The InheretanceChildSub class demonstrates inheritance in Java.
 * <p>
 * This class extends {@link InheretanceSuperPerant}, allowing it to access
 * static members (methods and variables) directly.
 * </p>
 * 
 * Features:
 * - Inherits static variable `a` from the parent class.
 * - Calls static methods `method1()`, `method2()`, and `method3()` from the parent class.
 *
 * @author Aashish
 * @version 1.0
 */
public class InheretanceChildSub extends InheretanceSuperPerant {

    /**
     * The main method demonstrates how static members from a parent class
     * can be accessed in a child class.
     *
     * @param args Command-line arguments (not used in this example).
     */
    public static void main(String[] args) {

        // Accessing the static variable from the parent class
        System.out.println(a);

        // Calling static methods from the parent class
        method1();
        method2();
        method3();
    }
}