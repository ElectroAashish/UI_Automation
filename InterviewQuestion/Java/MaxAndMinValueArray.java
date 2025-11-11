package Java;

import java.util.Arrays;

/**
 * This program finds the maximum and minimum values in an array,
 * and also finds the second highest and second lowest values
 * using sorting and direct comparison techniques.
 */
public class MaxAndMinValueArray {

    public static void main(String[] args) {
        // Initialize the array with predefined values
        int a[] = {2, 9, 4, 100, 10, 6, 1};

        // Finding the maximum value using a linear scan
        int max = a[0]; // Assume the first element is the maximum
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i]; // Update max if a larger value is found
            }
        }
        System.out.println("Maximum Value: " + max);

        // Finding the minimum value using a linear scan
        int min = a[0]; // Assume the first element is the minimum
        for (int i = 1; i < a.length; i++) {
            if (a[i] < min) {
                min = a[i]; // Update min if a smaller value is found
            }
        }
        System.out.println("Minimum Value: " + min);

        // Sorting the array in descending order to find second highest
        int tempMax;
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] < a[j]) { // Swap elements for descending order
                    tempMax = a[i];
                    a[i] = a[j];
                    a[j] = tempMax;
                }
            }
        }
        System.out.println("Second Highest Value: " + a[1]); // Second largest element
        System.out.println(Arrays.toString(a));

        // Sorting the array in ascending order to find second lowest
        int tempMin;
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] > a[j]) { // Swap elements for ascending order
                    tempMin = a[i];
                    a[i] = a[j];
                    a[j] = tempMin;
                }
            }
            if (i == 1) { // Break after sorting first two elements (optimization)
                break;
            }
        }
        System.out.println("Second Lowest Value: " + a[1]);
        

        // Optimized way to find second largest without sorting
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            if (a[i] > largest) { 
                secondLargest = largest; // Update second largest before replacing largest
                largest = a[i]; 
            } else if (a[i] > secondLargest && a[i] != largest) {
                secondLargest = a[i]; // Ensure second largest is distinct from largest
            }
        }
        System.out.println("Optimized Second Largest: " + secondLargest);

        // Optimized way to find second smallest without sorting
        int minimum = Integer.MAX_VALUE;
        int secondMinimum = Integer.MAX_VALUE;
        for (int i = 0; i < a.length; i++) {
            if (a[i] < minimum) {
                secondMinimum = minimum; // Update second smallest before replacing smallest
                minimum = a[i];
            } else if (a[i] < secondMinimum && a[i] != minimum) {
                secondMinimum = a[i]; // Ensure second smallest is distinct from smallest
            }
        }
        System.out.println("Optimized Second Minimum: " + secondMinimum);
    }
}