package JavaPractices;

public class StringSwap {

	public static void main(String[] args) {
		
		// Take two string s1 and s2 which we need to swap.
		String s1 = "Aashish";
		String s2 = "Monika";

		// Combine both the strings s1 and s2 using the concatenation(+) operator
		s1 = s1 + s2;

		// Use the substring method to get the subset of the combined string
		s2 = s1.substring(0, s1.length() - s2.length());
		s1 = s1.substring(s2.length());

		System.out.println("s1 =" + s1);
		System.out.println("s2 =" + s2);

	}

}
