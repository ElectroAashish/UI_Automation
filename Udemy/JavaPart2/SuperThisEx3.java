package JavaPart2;

import org.testng.annotations.Test;

public class SuperThisEx3 extends SuperThisEx2 {
	
	@Test
	public int method() {

		SuperThisEx2 obj=new SuperThisEx2(2,3);
		return obj.method();
	}

}
