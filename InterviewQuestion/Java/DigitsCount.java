package Java;

public class DigitsCount {
	public static void main(String[] args) {
	       int a=12345;
	       int count=0;
	       while(a!=0) {
	    	   a=a/10;
	    	   count++;
	       }
	       System.out.println(count); 
	       
	       int[] b= {1,2,3,4,5,6};
	       int count1=0;
	       for(int i=0;i<b.length;i++) {
	    	    count1++;
	       }
	       System.out.println(count1); 
	       }

}
