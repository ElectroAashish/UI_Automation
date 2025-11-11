package JavaPart2;

public class SuperThisEx2 {

	int a;
	int b;
	
	public SuperThisEx2(int a, int b) {
	
		this.a=a;
		this.b=b;
		
	}

	public int method() {
       
		int c=a+b;
		System.out.println(c=a+b);
		return c;
		
		
		
	}

}
