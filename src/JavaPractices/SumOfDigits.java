package JavaPractices;

/**
 * Java program to calculate the sum of all digits of a given number.
 * Example: 549 => (5 + 4 + 9) = 18
 */
public class SumOfDigits {

    /**
     * Method to compute the sum of all digits in the given number.
     * @param num - The input integer whose digits need to be summed.
     * @return The sum of the digits.
     */
    public static int getSumOfAllDigits(int num) {
        // Variable to store the sum of digits.
        int sum = 0;

        // Extract each digit and add to sum.
        while (num != 0) {
            int rem = num % 10; // Get the last digit.
            sum = sum + rem; // Add to the sum.
            num = num / 10; // Remove the last digit.
        }
        return sum; // Return the computed sum.
    }

    public static void main(String[] args) {
        // Pass an integer to the method and print the result.
        System.out.println(getSumOfAllDigits(549));
    }
}