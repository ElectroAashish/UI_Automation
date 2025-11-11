package Java;  // Defines the package name where the class resides

import org.bouncycastle.util.Arrays;  // Importing BouncyCastle utility class for array comparison

/**
 * The ArrayEquals class demonstrates two different approaches to compare arrays:
 * 1. Using the `Arrays.areEqual()` method from the BouncyCastle library.
 * 2. Using a manual comparison by iterating over array elements.
 */
public class ArrayEquals {

    /**
     * The main method serves as the entry point for the program.
     * It initializes two integer arrays and two string arrays,
     * compares them using two different approaches,
     * and prints whether they are equal.
     */
    public static void main(String[] args) {

        // Declaration and initialization of two integer arrays
        int a1[] = {1, 2, 3, 4, 5};  
        int a2[] = {1, 2, 3, 4, 5};  

        // Declaration and initialization of two string arrays
        String a3[] = {"Aashish", "Yadav", "Monika", "Yadav"};
        String a4[] = {"Aashish", "Yadav", "Monika", "Yadav"};

        // Boolean variable to store the manual comparison result
        boolean status = true;

        /**
         * First method: Using `Arrays.areEqual()`.
         * This method compares both arrays and returns true if they are equal.
         */
        boolean status1 = Arrays.areEqual(a1, a2);
        System.out.println("Comparison using Arrays.areEqual() for integers: " + status1);

        boolean status2 = Arrays.areEqual(a3, a4);
        System.out.println("Comparison using Arrays.areEqual() for strings: " + status2);

        /**
         * Second method: Manual comparison by checking element-wise equality.
         * Steps:
         * 1. First, check if both arrays have the same length.
         * 2. If they do, iterate over the elements and compare them one by one.
         */
        if (a1.length == a2.length) {  // Ensure arrays have the same size
            for (int i = 0; i < a1.length; i++) {  // Iterate over each index
                if (a1[i] != a2[i]) {  // If a mismatch is found
                    status = false;  // Set status to false
                    break;  // Exit loop early since arrays are not equal
                }
            }
        } else {
            status = false;  // If lengths differ, arrays are not equal
        }

        // Print the result of manual comparison for integers
        System.out.println("Manual comparison result for integers: " + status);

        // Reset status for string comparison
        status = true;

        /**
         * Second method applied for string array.
         * Steps:
         * 1. Check if both string arrays have the same length.
         * 2. If yes, iterate over the elements and compare them one by one.
         */
        if (a3.length == a4.length) {
            for (int i = 0; i < a3.length; i++) {
                if (!a3[i].equals(a4[i])) {  // Use `equals()` for string comparison
                    status = false;
                    break;
                }
            }
        } else {
            status = false;
        }

        // Print the result of manual comparison for strings
        System.out.println("Manual comparison result for strings: " + status);
    }
}