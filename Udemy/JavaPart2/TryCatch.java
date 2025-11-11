package JavaPart2;

/**
 * This class demonstrates exception handling in Java using a try-catch-finally block.
 * The program attempts to perform a division operation that may lead to an ArithmeticException.
 * 
 * Exception Handling:
 * Exception handling in Java allows a program to deal with runtime errors gracefully
 * instead of crashing unexpectedly. The try block contains code that may generate an 
 * exception, while catch blocks handle specific exceptions and provide a way to recover.
 * The finally block ensures that specific code is executed, regardless of whether an exception occurs.
 */
public class TryCatch {

    /**
     * The main method serves as the entry point of the Java application.
     * It demonstrates how Java handles division by zero using try-catch-finally blocks.
     */
    public static void main(String[] args) {

        // Declare two integer variables
        int a = 10;  // Numerator
        int b = 0;   // Denominator (which will cause an exception)

        try {
            // Attempt to divide 'a' by 'b'
            int c = a / b;  // This will trigger an ArithmeticException (division by zero)
            System.out.println(c);  // This line won't execute due to the exception occurrence
        } 
        catch (ArithmeticException e) { 
            /**
             * This catch block handles ArithmeticException specifically.
             * An ArithmeticException occurs when a mathematical operation results in an illegal computation,
             * such as division by zero.
             */
            System.out.println("Error: Division by zero is not allowed.");
        } 
        catch (Exception e) { 
            /**
             * This catch block handles all other unexpected exceptions that might occur.
             * The Exception class is the parent class for all exceptions, making this a generic handler.
             */
            System.out.println("An error occurred: " + e.getMessage());
        } 
        finally {
            /**
             * The finally block is always executed regardless of whether an exception occurs.
             * It ensures that necessary cleanup actions (such as closing resources) are performed.
             */
            System.out.println("Finally block always executes, regardless of success or failure.");
        }
    }
}