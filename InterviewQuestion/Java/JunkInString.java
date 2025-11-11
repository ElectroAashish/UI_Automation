package Java;

public class JunkInString {
	public static void main(String[] args) {
		String s="!@#$%^ Aashish &*() Yadav";
		String s1=s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s1);
	}
}
