package Java;

/**
 * This program reverses each word in a given string while maintaining the word order.
 */
public class ReverseWordsInString {
	
	public static void main(String[] args) {
		
		// Step 1: Define the input string
		String S1 = "My Name Is Aashish Yadav and my name is monika";
		
		// Step 2: Split the string into words using space as a delimiter
		String[] words = S1.split(" ");

		// Step 3: Initialize an empty string to store the final reversed words
		String reversString = "";

		// Step 4: Iterate through the words array using a normal for loop
		/*for(int j = 0; j < words.length; j++) {  
			String revers = "";

			// Step 5: Reverse each word character by character
			for(int i = words[j].length() - 1; i >= 0; i--) {
				revers = revers + words[j].charAt(i);
			}

			// Step 6: Append the reversed word to the final output string with a space
			reversString = reversString + revers + " ";
		}

		// Step 7: Print the final reversed words string
		System.out.println(reversString);*/

		        // Step 4: Iterate through each word in the array
		        for (String word : words) {
		            // Step 5: Use StringBuilder to reverse the word efficiently
		            StringBuilder sb = new StringBuilder(word);
		            sb.reverse();  // Reverse the characters within the word
		            String reversWord = sb.toString(); // Convert reversed StringBuilder to String
		            
		            // Step 6: Append the reversed word to the final output string with a space
		            reversString = reversString + reversWord + " ";
		        }

		        // Step 7: Print the final reversed words string
		        System.out.println(reversString);
		    }
	}