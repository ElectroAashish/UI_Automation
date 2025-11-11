package JavaOOPs;  // Declaring the package for organization

/**
 * The `InheritanceConstructorEx3` class demonstrates encapsulation and method execution
 * in Java, using a constructor and instance methods.
 */
public class InheritanceConstructorEx3 {
	

    // Instance variables to store object state
    int a;  // Integer variable to be modified
    String s;  // String variable to hold textual data

    /**
     * Constructor to initialize an object with values for `a` and `s`.
     *
     * @param a The integer value for the instance variable `a`.
     * @param s The string value for the instance variable `s`.
     */
    public InheritanceConstructorEx3(int a, String s) {
        this.a = a;  // Assigning parameter value to instance variable
        this.s = s;  // Assigning parameter value to instance variable
    }

    /**
     * Decrements the integer variable `a` by 1.
     * Prints and returns the updated value.
     *
     * @return The decremented integer value.
     */
    public int decrement() {
        a--;  // Decreasing instance variable `a` by 1
        System.out.println(a);  // Printing the updated value
        return a;  // Returning the modified value
    }

    /**
     * Prints the stored string value `s`.
     */
    public void method() {
        System.out.println(s);  // Outputting the stored string
    }
}