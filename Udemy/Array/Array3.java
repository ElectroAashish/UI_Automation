package Array;

/**
 * The Array3 class finds the maximum element from the column
 * that contains the minimum element in a 2D array.
 */
public class Array3 {

    public static void main(String[] args) {
        /*
         * Initializing a 3x3 matrix.
         * Each row represents a set of values in a two-dimensional array.
         * Example structure:
         *  2  4  5
         *  3  2 10
         *  1  2  0
         */
        int abc[][] = { {2, 4, 5}, {3, 2, 10}, {1, 2, 0} };

        // Step 1: Find the minimum element in the array and its column index
        int min = abc[0][0]; // Assume the first element is the minimum
        int minColumn = 0; // To track the column index of the minimum value

        for (int i = 0; i < 3; i++) { // Loop through rows
            for (int j = 0; j < 3; j++) { // Loop through columns
                if (abc[i][j] < min) { // If a smaller value is found
                    min = abc[i][j]; // Update minimum
                    minColumn = j;  // Track its column index
                }
            }
        }

        // Step 2: Find the maximum element in the column where the minimum value was found
        int max = abc[0][minColumn]; // Start with the first element of that column
        int k = 0;
        while (k < 3) { // Loop through all rows in the chosen column
            if (abc[k][minColumn] > max) { // If a larger value is found
                max = abc[k][minColumn]; // Update max
            }
            k++; // Move to the next row
        }

        // Output the result
        System.out.println("Maximum value in the column containing the minimum element: " + max);
    }
}