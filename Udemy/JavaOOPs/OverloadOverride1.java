package JavaOOPs;

/**
 * The OverloadOverride1 class demonstrates **Method Overloading** in Java.
 * 
 * Method Overloading allows multiple methods to have the same name 
 * but different parameter lists. The compiler determines which method to call
 * based on the number and type of arguments provided.
 *
 * Author: Aashish Yadav
 */
public class OverloadOverride1 {

    /**
     * Method with a single integer parameter.
     * Prints the integer value provided.
     *
     * @param a Integer value to be printed
     */
    public void method1(int a) {
        System.out.println(a);
    }

    /**
     * Overloaded method with a single String parameter.
     * Prints the String value provided.
     *
     * @param a String value to be printed
     */
    public void method1(String a) {
        System.out.println(a);
    }

    /**
     * Overloaded method with two integer parameters.
     * Prints both integer values separated by a space.
     *
     * @param a First integer value
     * @param b Second integer value
     */
    public void method1(int a, int b) {
        System.out.println(a + " " + b);
    }
}