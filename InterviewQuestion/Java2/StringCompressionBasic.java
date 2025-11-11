package Java2;

public class StringCompressionBasic {
	public static void main(String[] args) {
		String str="Aaabbbccccddddd";
		str=str.toLowerCase();
		StringBuilder StringBuilder=new StringBuilder();
		int count=1;
		for(int i=0;i<str.length();i++) {
			while(i+1<str.length() && str.charAt(i)==str.charAt(i+1)) {
				count++;
				i++;
			}
			StringBuilder.append(str.charAt(i)).append(count);
			count=1;
		}	
		System.out.println("Orignal string : "+str);
		System.out.println("Compressed string : "+StringBuilder.toString());
	}
}