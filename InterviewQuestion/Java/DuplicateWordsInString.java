package Java;
import java.util.*;

public class DuplicateWordsInString {
    public static void main(String[] args) {
    	
        String text = "This is a test string string with duplicate words words in in it";
        
        HashMap<String, Integer> wordCounts = new HashMap<>();
        
        String[] words = text.toLowerCase().split(" ");
        
        System.out.print(Arrays.toString(words));
        System.out.println();
        for(String word:words) {
        	System.out.print(word+", ");
        }
        
        for (int i = 0; i < words.length; i++) {
            wordCounts.put(words[i], wordCounts.getOrDefault(words[i], 0) + 1);
        }
        for (Map.Entry<String, Integer> entry : wordCounts.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }
}