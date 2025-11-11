package Java2;
//Count of vowels and consonant in given string.
public class VowelsConsonentInString {
	public static void main(String[] args) {
		String input = "Aashish Yadav";
		String input1=input.toLowerCase();
		input1=input1.replaceAll("[^a-z]", "");
		System.out.println(input1);
		int vowels=0;
		int consonent=0;
		for (int i = 0; i < input1.length(); i++) {
			char chars=input1.charAt(i);
			if(chars=='a' || chars=='e' || chars=='i' || chars=='o' || chars=='u') {
				vowels++;
			}
			else {
				consonent++;
			}
		}
		System.out.println("Vowels :"+vowels+" Consonent :"+consonent);
	}
}
