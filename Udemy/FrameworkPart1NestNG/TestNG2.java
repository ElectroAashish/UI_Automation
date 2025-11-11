package FrameworkPart1NestNG;

// Importing necessary TestNG annotations
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

/**
 * TestNG2 class: Demonstrates the use of TestNG lifecycle methods and test execution.
 */
public class TestNG2 {

    /**
     * Test Method 3.
     * - Executes as part of the TestNG test suite.
     */
    @Test
    public void method3() {
        System.out.println("Hello TestNG3");
    }

    /**
     * Test Method 4.
     * - Regular test method that runs during execution.
     */
    @Test
    public void method4() {
        System.out.println("Hello TestNG4");
    }

    /**
     * Setup Method for the Test Suite.
     * - Runs **once before** all tests in the suite start.
     */
    @BeforeSuite
    public void method9() {
        System.out.println("Before Suite");
    }

    /**
     * Cleanup Method for the Test Suite.
     * - Runs **once after** all tests in the suite complete execution.
     */
    @AfterSuite
    public void method10() {
        System.out.println("After Suite");
    }

    /**
     * Setup Method for the Test Class.
     * - Runs **once before** any test method in this class executes.
     */
    @BeforeClass
    public void method11() {
        System.out.println("Before Class");
    }

    /**
     * Cleanup Method for the Test Class.
     * - Runs **once after** all test methods in this class finish executing.
     */
    @AfterClass
    public void method12() {
        System.out.println("After Class");
    }

    /**
     * Test Method 13.
     * - Executes as part of the TestNG test suite.
     */
    @Test
    public void method13() {
        System.out.println("Hello TestNG13");
    }
}