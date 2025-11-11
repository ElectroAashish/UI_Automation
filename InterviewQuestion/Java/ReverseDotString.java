package Java;
public class ReverseDotString {
    public static void main(String[] args) {
        String input = "Aashish.Yadav";
        
        // Split the string by the dot
        String[] parts = input.split(".");

        // Reverse each part individually
        String part1 = new StringBuilder(parts[0]).reverse().toString();
        String part2 = new StringBuilder(parts[1]).reverse().toString();

        // Concatenate in reverse order
        String output = part2 + "." + part1;

        System.out.println("Output: " + output);
    }
}
