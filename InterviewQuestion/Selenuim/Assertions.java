package Selenuim; // Typo in package name—recommend correcting it to 'Selenium'

import org.testng.Assert;                 // Importing TestNG's hard assertions
import org.testng.annotations.Test;       // Importing the TestNG @Test annotation     // Importing TestNG's basic soft assertion class
import org.testng.asserts.SoftAssert;

public class Assertions {

    // This method demonstrates hard assertions
    // Execution stops immediately if any assertion fails
//HardAssertion class is public and static so no need to create obj for that we can call all method by class name itself.Scripte stopped.
	//SoftAssertion class is not static so we need to create obj to use there methods. Script continue once fail or pass.
	//we have to use hard assertion when TC have dependencies if not use soft assertion
    @Test
    public static void HardAssertion() {
        // Checks if actual == expected; fails because false != null
        Assert.assertEquals(false, null); 

        // Checks if condition is false; here it's correctly false, so it passes
        Assert.assertFalse(false, null);  

        // Explicitly fails the test, with a message (null here, better to add a message)
        Assert.fail("Forcefully failing test case"); 
    }


        // This test method demonstrates the behavior of SoftAssert
        @Test
        public static void SoftAssertion() {
            // Creating an instance of SoftAssert to collect multiple assertion outcomes
            SoftAssert soft = new SoftAssert();  

            // ✅ This will pass, as actual == expected
            soft.assertEquals(false, false, "Values should be equal - soft.assertEquals failed");

            // ❌ This will fail, as actual == expected, but we're asserting they should not be equal
            soft.assertNotEquals(false, false, "Values are equal - soft.assertNotEquals failed");

            // Asserting all collected results; any failed assertion above will be reported here
            soft.assertAll();  // Marks the test as failed if any assertion failed
        }
    
}