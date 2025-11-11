package Java; // Defines the package name, organizing related classes together.

/**
 * The DigitCount class calculates the sum of digits in a given integer.
 * It follows a structured approach to extract and sum individual digits.
 */
public class DigitCount {
    
    /**
     * The main method serves as the entry point of the program.
     * It initializes an integer, extracts its digits, and calculates their sum.
     *
     * @param args Command-line arguments (not used in this program)
     */
    public static void main(String[] args) {
        
        // Initialize the integer whose digits need to be summed.
        int a = 12345;
        
        // Variable to store the sum of digits.
        int sum = 0;
        
        /**
         * Loop runs until the number is reduced to zero.
         * Each iteration extracts the last digit using modulus (%) 
         * and adds it to the sum, then removes the last digit using division (/).
         */
        while (a != 0) {
            
            // Extract the last digit using modulus operator.
            int rem = a % 10;
            
            // Add the extracted digit to the sum.
            sum = sum + rem;
            
            // Remove the last digit by integer division.
            a = a / 10;
        }
        
        // Print the final sum of digits.
        System.out.println("Sum of digits: " + sum);
    }
}