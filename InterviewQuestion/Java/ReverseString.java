package Java;

public class ReverseString {
	public static void main(String[] args) {
		String s="Aashish Yadav";
		String rev="";
		for(int i=s.length()-1;i>=0;i--) {
			rev=rev+s.charAt(i);
		}
		System.out.println(rev);
		
		StringBuffer StringBuffer=new StringBuffer(s);
		String rev1=StringBuffer.reverse().toString();
		System.out.println(rev1);
	}
}
