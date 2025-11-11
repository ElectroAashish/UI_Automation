package Java2;
//Reverse string without changing space position.
public class ReveseStringWithoutSpace {
	public static void main(String[] args) {
		String s1="This is a String";
		char [] arr=s1.toCharArray();
		char [] result=new char[arr.length];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==' ') {
				result[i]=' ';
			}
		}
		int j=arr.length-1;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=' ') {
				if(result[j]==' ') {
					j--;
				}
				result[j]=arr[i];
				j--;
			}
		}
		System.out.println(result);
	}
}
