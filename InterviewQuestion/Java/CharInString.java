package Java;

import java.util.HashMap;
import java.util.Map.Entry;

public class CharInString {
    public static void main(String[] args) {
        String s = "My name is Aashish Yadav";
        String s1=s.toLowerCase();
        char[] chars = s1.toCharArray();

        for (char c : chars) {
            System.out.print(c);
        }
        System.out.println("\n");

        HashMap<Character, Integer> hm = new HashMap<>();
        for (char c : chars) {
            if (c != ' ') {
                hm.put(c, hm.getOrDefault(c, 0) + 1);
            }
        }

        for (Entry<Character, Integer> entry : hm.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }
}