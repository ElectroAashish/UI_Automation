package Java2;
import java.util.Arrays;

public class Practices {
	public static void main(String[] args) {
		int[] input = { 0,1, 2, 3, 4, 5};
		int[] output = new int[input.length];
		int count=0;
		for(int i=0;i<input.length;i++) {
			if(input[i]!=0) {
				output[count]=input[i];
				count++;
			}
			else {
				i++;
			}
		}
		System.out.println(Arrays.toString(output));   //actual value
		System.out.println(output);   // object memory location reference
	}
}
