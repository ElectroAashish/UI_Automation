package JavaOOPs;  // Package declaration

import org.testng.annotations.Test; // Importing TestNG annotations

/**
 * InheretanceContractorEx1 demonstrates Java inheritance along with TestNG testing framework.
 * It extends InheritanceConstructorEx2, inheriting its properties and behaviors.
 */
public class InheretanceContractorEx1 extends InheritanceConstructorEx2 {
    
    /**
     * TestNG Test Method: method()
     * 
     * This method demonstrates object instantiation and method calls from the parent class.
     * It creates an instance of InheritanceConstructorEx2 and calls its methods.
     */
    @Test
    public void method() {
        
    	int a;
        // Creating an object of the parent class
        InheritanceConstructorEx2 obj = new InheritanceConstructorEx2(); 
        
        // Calling increment method with a sample integer value
        obj.increment(4);
        
        // Calling method1 from the object with a string parameter (Potential mismatch if parent class does not support this overload)
        obj.method1("Aashish"); 
        
        // Calling inherited methods directly
        increment(5);
        method1("Monika"); 
    }

    /**
     * TestNG Test Method: method2()
     * 
     * This method demonstrates object instantiation of another subclass 
     * and calling its methods.
     */
    @Test
    public void method2() {

        // Creating an object of InheritanceConstructorEx3 with parameters
        InheritanceConstructorEx3 obj1 = new InheritanceConstructorEx3(10, "Aasihsh");
        
        // Calling decrement method from InheritanceConstructorEx3
        obj1.decrement();
        
        // Calling method from InheritanceConstructorEx3
        obj1.method();
    }
    
    
}