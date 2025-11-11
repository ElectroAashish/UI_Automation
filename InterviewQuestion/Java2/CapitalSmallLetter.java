package Java2;
//count of capitals & small letter in a given string.
public class CapitalSmallLetter {
	public static void main(String[] args) {
		String s="My name is Aashish Yadav";
		int Capital=0;
		int Small=0;
		for(int i=0;i<s.length();i++) {
			char chars = s.charAt(i);
			if(chars==' ') {
				continue;
			}
			if(chars>='A' && chars<='Z') {
				Capital++;
			}
			else {
				Small++;
			}
		}
		System.out.println("Caplital Letter :"+Capital+" Small Letter :"+Small);
	}

}
