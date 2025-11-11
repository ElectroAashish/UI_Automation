package JavaOOPs;

/**
 * The Abstraction1 class demonstrates basic abstraction concepts in Java.
 * It contains two methods: one instance method and one static method.
 *
 * Abstraction in Java refers to hiding implementation details
 * and exposing only necessary functionalities.
 *
 * Author: Aashish Yadav
 */
public class Abstraction1 {

    /**
     * Instance method that prints "method4".
     * This method requires an instance of the class to be called.
     */
    public void method4() {
        System.out.println("Instance method4");
    }

    /**
     * Static method that prints "method5".
     * This method can be called without creating an object of the class.
     */
    public static void method5() {
        System.out.println("Static method5");
    }
}