package JavaPractices;

public class Practices {

	/**
	 * This program reverses each word in a given string while maintaining their order.
	 */
	    public static void main(String[] args) {
	        // Define the input string
	        String input = "My name is Aashish";
	        
	        // Split the string into words using space as a delimiter
	        String[] words = input.split(" ");
	        System.out.println(words);
	        
	        // Use StringBuilder to store the final result
	        StringBuilder reversedString = new StringBuilder();

	        // Iterate through each word and reverse it
	        for (String word : words) {
	            reversedString.append(new StringBuilder(word).reverse()) // Reverse the word
	                          .append(" "); // Add a space after each reversed word
	        }

	        // Print the final reversed word string after trimming any extra spaces
	        System.out.println(reversedString.toString().trim());
	    }
	}
	
