package FrameworkPart1NestNG;

// Importing necessary TestNG annotations
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

/**
 * TestNG1 class: Demonstrates the usage of TestNG annotations.
 * - Defines test methods and lifecycle hooks.
 * - Implements dependencies and conditional execution.
 */
public class TestNG1 {

    /**
     * Nested class TestNG: Contains TestNG test cases and lifecycle methods.
     */
    public class TestNG {
        
        /**
         * Test Method.
         * - Depends on `method1`; it will execute only if `method1` has successfully run.
         
        @Test(dependsOnMethods = {"method1"})
        public void method() {
            System.out.println("Hello TestNG");
        }*/

        /**
         * Test Method with Timeout.
         * - Must complete execution within 2000ms.
         * - If execution exceeds the time limit, the test will fail.
         */
        @Test(timeOut = 2000)
        public void method0() {
            System.out.println("Hello TestNG0");
        }

        /**
         * Disabled Test Method.
         * - This method will NOT be executed.
         * - Used for temporarily disabling test cases.
         */
        @Test(enabled = false)
        public void method14() {
            System.out.println("Hello TestNG14");
        }

        /**
         * Test Method 1.
         * - Belongs to the group "Group".
         * - Can be selectively executed based on testng.xml configurations.
         */
        @Test(groups = ("Group"))
        public void method1() {
            System.out.println("Hello TestNG1");
        }

        /**
         * Regular Test Method.
         * - Will be executed independently.
         */
        @Test
        public void method2() {
            System.out.println("Hello TestNG2");
        }

        /**
         * Setup Method for Test Execution.
         * - Runs **once before** any test in the class starts.
         */
        @BeforeTest
        public void method5() {
            System.out.println("Before Test");
        }

        /**
         * Cleanup Method for Test Execution.
         * - Runs **once after** all tests in the class finish executing.
         */
        @AfterTest
        public void method6() {
            System.out.println("After Test");
        }

        /**
         * Pre-Test Setup Method.
         * - Runs **before each test method** to set up preconditions.
         */
        @BeforeMethod
        public void method7() {
            System.out.println("Before Method");
        }

        /**
         * Post-Test Cleanup Method.
         * - Runs **after each test method** to clean up resources.
         */
        @AfterMethod
        public void method8() {
            System.out.println("After Method");
        }
    }
}