package Java2;
import java.util.LinkedHashSet;
import java.util.Set;
//Remove duplicate words in a string.
public class RemoveDupInString {
	public static void main(String[] args) {
		String s="Aashish Yadav Monika Yadav";
		Object[] input= s.split(" ");
		Set<Object> set=new LinkedHashSet<Object>();
		for(Object value:input) {
			set.add(value);
		}
		System.out.println(set.toString());
	}
}
