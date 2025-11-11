package JavaOOPs;  // Declares the package containing this class

import org.testng.annotations.AfterMethod;  // Importing TestNG annotation

/**
 * The `InheritanceConstructorEx2` class demonstrates basic method definitions 
 * and TestNG annotations for unit testing.
 */
public class InheritanceConstructorEx2 {

    // Instance variables (currently commented out)
    // private int a;
    // private String s;

    /**
     * This method increments the provided integer value and returns the updated result.
     * 
     * @param a The integer value to be incremented.
     * @return The incremented value.
     */
    public int increment(int a) {
        a++;  // Incrementing the local copy of `a`
        System.out.println(a);  // Printing the incremented value
        return a;  // Returning the updated value
    }

    /**
     * This method prints the given string.
     * 
     * @param s The string to be printed.
     */
    public void method1(String s) {
        System.out.println(s);  // Printing the received string
    }

    /**
     * TestNG `@AfterMethod` annotation ensures this method is executed 
     * after each test method runs.
     * Useful for cleanup or logging purposes.
     */
    @AfterMethod
    public void afterMethod() {
        System.out.println("after method");  // Indicates post-test execution
    }
}