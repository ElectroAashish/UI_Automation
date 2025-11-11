package Java2;

import java.util.Arrays;

public class AnagramsString {
	public static void main(String[] args) {
		String s1="Listen";
		String s2="Silent";
		s1=s1.toLowerCase();
		s2=s2.toLowerCase();
		s1=s1.replaceAll("//s", "");
		s2=s2.replaceAll("//s", "");
		char [] arr1=s1.toCharArray();
		char [] arr2=s2.toCharArray();
		if(arr1.length!=arr2.length) {
			System.out.println("String are not anagrams length are different");
		}
		else{
			Arrays.sort(arr1);
			Arrays.sort(arr2);
			if(Arrays.equals(arr1, arr2)) {
				System.out.println("String are anagrams");
			}
			else {
				System.out.println("String are not anagrams");
			}
		}
	}
}