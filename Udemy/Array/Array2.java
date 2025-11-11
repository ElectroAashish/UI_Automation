package Array;

/**
 * The Array2 class demonstrates the use of multi-dimensional arrays in Java.
 * It initializes a 2D array and prints its values using nested loops.
 */
public class Array2 {

    /**
     * The main method serves as the entry point of the program.
     * It initializes a two-dimensional array and prints its elements.
     *
     * @param args Command-line arguments (not used in this program)
     */
    public static void main(String[] args) {
        // TODO: Auto-generated method stub (if required, remove or implement)

        /*
         * Multi-Dimensional Arrays in Java:
         * - A two-dimensional array consists of rows and columns.
         * - Syntax: dataType[][] arrayName = new dataType[rows][columns];
         * - Each element is accessed using arrayName[rowIndex][columnIndex].
         */

        // Declare and initialize a 2x3 integer array
        int a[][] = new int[2][3];

        // Assign values to the array
        a[0][0] = 2;
        a[0][1] = 4;
        a[0][2] = 5;
        a[1][0] = 3;
        a[1][1] = 4;
        a[1][2] = 7;

        // Alternative way to declare and initialize a 2D array in one step
        int b[][] = {{2, 4, 5}, {3, 4, 7}, {5, 2, 1}};
        System.out.println("Example value from 'b': " + b[2][1]); // Accessing a specific element

        /*
         * Iterating through a 2D array:
         * - Use nested loops where the outer loop iterates over rows
         * - Inner loop iterates over columns
         */
        System.out.println("Elements in array 'a':");
        for (int i = 0; i < 2; i++) { // Loop through rows
            for (int j = 0; j < 3; j++) { // Loop through columns
                System.out.println("a[" + i + "][" + j + "] = " + a[i][j]); // Print array values
            }
        }
    }
}