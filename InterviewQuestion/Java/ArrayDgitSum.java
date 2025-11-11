package Java;  // Defines the package name where the class resides

/**
 * The ArrayDgitSum class demonstrates how to calculate the sum of array elements using two different approaches:
 * 1. Using a traditional for loop with an index.
 * 2. Using an enhanced for loop.
 */
public class ArrayDgitSum {

    /**
     * The main method serves as the entry point of the program.
     * It initializes an integer array, calculates the sum using two different loops, and prints the results.
     */
    public static void main(String[] args) {

        // Declaration and initialization of an integer array
        int a1[] = {1, 2, 3, 4, 5, 6};  

        // Variables to store the sum of array elements
        int sum1 = 0;
        int sum2 = 0;

        /**
         * First method: Using a traditional for loop.
         * It iterates through the array using an index and accumulates the sum of elements.
         */
        for (int i = 0; i <= a1.length - 1; i++) {
            sum1 = sum1 + a1[i];  // Adds each element to sum1
        }

        /**
         * Second method: Using an enhanced for loop.
         * This loop directly iterates through array elements without using an index.
         */
        for (int j : a1) {
            sum2 = sum2 + j;  // Adds each element to sum2
        }

        // Prints the computed sum values
        System.out.println("Sum using traditional for loop: " + sum1);
        System.out.println("Sum using enhanced for loop: " + sum2);
    }
}