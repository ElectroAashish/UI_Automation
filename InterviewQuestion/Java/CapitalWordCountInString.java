package Java;

/**
 * This program counts and displays all uppercase letters in a given string.
 */
public class CapitalWordCountInString {

    public static void main(String[] args) {
        
        // Step 1: Initialize counter variable for uppercase letter count
        int count = 0;

        // Step 2: Define the input string
        String s1 = "My Name Is Aashish Yadav";

        // Step 3: Loop through each character in the string
        for (int i = 0; i < s1.length(); i++) {
            // Step 4: Check if the character is an uppercase letter (A-Z)
            if (s1.charAt(i) >= 'A' && s1.charAt(i) <= 'Z') {
                count++; // Increment counter
                System.out.print(s1.charAt(i) + " "); // Print the uppercase letter
            }
        }

        // Step 5: Print a newline for better output formatting
        System.out.println();
        
        // Step 6: Print the total count of uppercase letters
        System.out.println("Total uppercase letters: " + count);
    }
}