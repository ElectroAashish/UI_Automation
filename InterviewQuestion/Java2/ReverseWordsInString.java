package Java2;
//Reverse words in a given string.
public class ReverseWordsInString {
	public static void main(String[] args) {
		String input="This is a String";
		String[] words=input.split(" ");
		String output="";
		for(String word:words) {
			String rev="";
			for(int i=word.length()-1;i>=0;i--) {
				rev=rev+word.charAt(i);
			}
			output=output+rev+" ";
		}
		System.out.println(output);
	}

}
