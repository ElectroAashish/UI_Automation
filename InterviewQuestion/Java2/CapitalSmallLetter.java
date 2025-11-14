package Java2;
//count of capitals & small letter in a given string.
public class CapitalSmallLetter {
	public static void main(String[] args) {
		String s="My name is Aashish Yadav";
		int Capital=0;
		int Small=0;
		Object Char="";
		for(int i=0;i<s.length();i++) {
			Char="";
			char chars = s.charAt(i);
			if(chars==' ') {
				continue;
			}
			if(chars>='A' && chars<='Z') {
				Capital++;
				Char=chars;
				System.out.println("Capital Letter :"+Char);
			}
			else {
				Small++;
				Char=chars;
				System.out.println("Small Letter Letter :"+Char);
			}
		}
		System.out.println("Caplital Letter :"+Capital+" Small Letter :"+Small);
	}

}
