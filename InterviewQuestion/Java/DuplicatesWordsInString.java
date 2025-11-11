package Java;

public class DuplicatesWordsInString {
	
	public static void main(String[] args) {
		String s1="my name is aashish yadav";
		for(int i=0;i<=s1.length()-1;i++) {
			for(int j=1;j<s1.length();j++) {
				if(s1.charAt(i)==s1.charAt(j)) {
					System.out.println("This is duplicate char : "+s1.charAt(i));
				}
				else {
					System.out.println("This is not a duplicate char : "+s1.charAt(i));
				}
			}
		}
	}
}
