package Java2;

public class Practices1 {
	public static void main(String[] args) {
		String str="aabbbccccdee";
		str=str.toUpperCase();
		int[] count=new int[256];
		for(int i=0;i<str.length();i++) {
			//count[str.charAt(i)]=count[str.charAt(i)]++;
			count[str.charAt(i)]++;
		}
		char fristNonRepeatingChar=0;
		for(int i=0;i<str.length();i++) {
			if(count[str.charAt(i)]==1) {
				fristNonRepeatingChar=str.charAt(i);
				break;
			}
		}if(fristNonRepeatingChar!=0) {
		System.out.println("Frist non repeating character : "+fristNonRepeatingChar);
		}
		else {
			System.out.println("No non repeating character");
		}
	}

}
