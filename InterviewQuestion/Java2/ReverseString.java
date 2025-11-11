package Java2;
//Reverse string.
public class ReverseString {
	    public static void main(String[] args) {
	        String str = "this is a string";
	        StringBuilder reversed = new StringBuilder(str).reverse();
	        System.out.println(reversed.toString());
	        String str1 = "";
	        for(int i=str.length()-1;i>=0;i--) {
	        	str1=str1+str.charAt(i);
	        }
	        System.out.println(str1);
	    }
	}
