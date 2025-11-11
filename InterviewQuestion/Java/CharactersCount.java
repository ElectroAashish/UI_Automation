package Java;

public class CharactersCount {
	public static void main(String[] args) {
		String s="as dfg hjkl@";
		String s1=s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s1);
		
	}

}
