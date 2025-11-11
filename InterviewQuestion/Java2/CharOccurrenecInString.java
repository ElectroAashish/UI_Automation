package Java2;
import java.util.HashMap;
import java.util.Map;
//Occurrence of each character in a string.
public class CharOccurrenecInString {
	public static void main(String[] args) {
		String str="Aashish Yadav 11228";
		str=str.toLowerCase();
		char [] chars=str.toCharArray();
		Map<Character,Integer> hm=new HashMap<Character,Integer>();
		for(char c:chars) {
			if(c==' ') {
				continue;
			}
			if(hm.containsKey(c)) {
				hm.put(c, hm.get(c)+1);
			}
			else {
				hm.put(c, 1);
			}
		}
		for(Map.Entry<Character,Integer> entry:hm.entrySet()) {
			System.out.println(entry.getKey()+" :"+entry.getValue());
		}
	}
}
