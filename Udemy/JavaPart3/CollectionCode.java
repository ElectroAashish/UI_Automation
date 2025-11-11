package JavaPart3;

import java.util.ArrayList;

public class CollectionCode {
	
	public static void main(String[] args) {
		
		//print repeatation of an string with count and uniqe string in the Array?
		
		String s[]= {"Aa","Bb","Cc","Dd","Aa","Bb","Bb","Cc","Cc","Cc"};
		
		ArrayList<String> al=new ArrayList<String>();
		int k=0;
		for(int i=0;i<s.length;i++) {
			al.add(s[i]);
			if(!al.contains(s[i])) {	
				k++;
				System.out.println(al.get(i)+"-"+k);		
			}			
		}
	}
}
