package Java2;

import java.util.Arrays;
//1st, 2nd, nth element for the array from starting or from ending
public class ArraySort {
	public static void main(String[] args) {
		int[] intArray= {1,0,9,8,0,7,6,5,4,3,2,1};
		int temp;
		for(int i=0;i<intArray.length;i++) {
			for(int j=i+1;j<intArray.length;j++) {
				if(intArray[i]>intArray[j]) {
					temp=intArray[i];
					intArray[i]=intArray[j];
					intArray[j]=temp;
				}
			}
		}
		System.out.println(Arrays.toString(intArray));
		
		for(int k=0;k<intArray.length;k++) {
			System.out.print(intArray[k]);
		}
		System.out.println();
		System.out.println(intArray[intArray.length-3]);
		System.out.println(intArray[intArray.length-1]);
		System.out.println(intArray[0]);
		System.out.println(intArray[2]);
	}
}
