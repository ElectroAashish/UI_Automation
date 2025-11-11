package Java;

import java.util.HashSet;
import java.util.Set;

public class DuplicateElementInArray {
	public static void main(String[] args) {
	String[] arr= {"Aashish","Yadav","Monika","Yadav","Aashish","Monika"};
	for(int i=0;i<=arr.length-1;i++) {	
		for(int j=i+1;j<=arr.length-1;j++) {
			if(arr[i].equals(arr[j])) {
				System.out.println("Duplicate element is:: "+arr[i]);
			}
			}
		}
	
	Set<String> set=new HashSet<String>();
	for(String e:arr) {
		if(set.add(e)==false) {
			System.out.println(e);
		}
	}
	 }
  }
