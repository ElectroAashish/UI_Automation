package Array;

/**
 * The Array1 class demonstrates basic array initialization and traversal in Java.
 * It declares and initializes arrays, then prints their elements using a loop.
 */
public class Array1 {

    /**
     * The main method serves as the entry point of the program.
     * It initializes integer arrays and prints their elements.
     *
     * @param args Command-line arguments (not used in this program)
     */
    public static void main(String[] args) {
        // TODO: Auto-generated method stub (if required, remove or implement)

        /*
         * Arrays in Java:
         * - An array is a container that stores multiple values of the same data type.
         * - Arrays are zero-indexed, meaning the first element is at index 0.
         */

        // Declare an integer array and allocate memory for 5 values
        int a[] = new int[5];
        
        // Initialize values in the array
        a[0] = 2;
        a[1] = 6;
        a[2] = 1;
        a[3] = 9;
        a[4] = 12;

        // Alternative way to declare and initialize an array in one step
        int b[] = {1, 4, 3, 5, 7, 8};

        // Iterate through the array and print each element
        for (int i = 0; i < b.length; i++) {
            System.out.println(b[i]); // Retrieve values present in this array
        }
    }
}