package Java2;
import java.util.LinkedHashSet;
import java.util.Set;
//Remove duplicates from string.
public class RemoveDuplicatesCharsInString {
	    public static void main(String[] args) {
	        String input = "programming";
	        char[] chars=input.toCharArray();
	        String result = "";
	        Set<Character> set = new LinkedHashSet<>();
	        for (char ch : chars) {
	            if (set.add(ch)) {
	                result = result + ch;
	            }
	        }
            System.out.println("Original: " + input);
	        System.out.println("Without duplicates: " + result);
	    }
}