package Java2;

public class MissingNumber {
	public static void main(String [] args) {
		int [] input= {1,2,3,4,6,7,8,9};
		int n=(input.length)+1;
		int count=n*(n+1)/2;
		int count1=0;
		for(int int1 : input) {
			count1=count1+int1;
		}
		int expectedCount=count-count1;
		System.out.println(expectedCount);
	}
}
