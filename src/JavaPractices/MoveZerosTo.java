package JavaPractices;
import java.util.Arrays;

public class MoveZerosTo {
	
	public static int[] MoveZrosToRight(int[] arr) {
		if(arr.length==1) {
			return arr;
		}
		int[] newArr=new int[arr.length];
		int count=0;
		for(int number: arr) {
			if(number!=0) {
				newArr[count]=number;
				count++;
			}
		}
		return newArr;	
	}
	public static int[] MoveZrosToLeft(int [] arr) {
		if(arr.length==0) {
			return arr;
		}
		int[] newArr=new int[arr.length];
		int count=arr.length-1;
		for(int number: arr) {
			if(number!=0) {
				
			}
		}
		return newArr;
	}
    public static void main(String[] args ) {
    	
    	int [] arr= {1,0,2,3,7,0,8,0};
    	System.out.println(Arrays.toString(MoveZrosToRight(arr)));
    	arr= new int [] {1};
    	System.out.println(Arrays.toString(MoveZrosToRight(arr)));
    	arr= new int [] {0,0,0};
    	System.out.println(Arrays.toString(MoveZrosToRight(arr)));
    	arr= new int [] {1,2,3};
    	System.out.println(Arrays.toString(MoveZrosToRight(arr)));
    	
       
    }
}