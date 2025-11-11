package FrameworkPart1NestNG;

// Importing necessary TestNG annotations for test execution and data-driven testing
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

/**
 * TestNG3 class: Demonstrates the use of TestNG for parameterized and data-driven testing.
 * Features:
 * - Parameterized tests using `@Parameters`.
 * - Data-driven tests using `@DataProvider`.
 * - Multiple test methods demonstrating execution logic.
 */
public class TestNG3 {

    /**
     * Parameterized Test Method using "URL".
     * - Retrieves the value from TestNG XML and prints it.
     * - Requires a corresponding entry in `testng.xml`.
     */
    @Parameters("URL")
    @Test
    public void method(String url) {
        System.out.println("URL: " + url);
    }

    /**
     * Incorrect Parameter Handling (Needs @Parameters Annotation).
     * - This method expects a parameter but lacks the @Parameters annotation.
     * - Solution: Add `@Parameters("URL")` above this method.
     */
    @Test
    public void method1(String url) {
        System.out.println("URL: " + url);
    }

    /**
     * Parameterized Test Method using "A".
     * - Retrieves an integer value from the TestNG XML file.
     * - Requires proper type handling in XML configuration.
     */
    @Parameters("A")
    @Test
    public void method2(Integer variable) {
        System.out.println("Parameter A: " + variable);
    }

    /**
     * Incorrect Parameter Handling (Needs @Parameters Annotation).
     * - This method expects an integer parameter but lacks the `@Parameters` annotation.
     * - Solution: Add `@Parameters("A")` above this method.
     */
    @Test
    public void method3(Integer variable) {
        System.out.println("Parameter A: " + variable);
    }

    /**
     * Data-Driven Test Method.
     * - Retrieves multiple sets of username/password combinations using `@DataProvider`.
     * - Test executes multiple times with different data values.
     */
    @Test(dataProvider = "getData")
    public void method4(String username, String password) {
        System.out.println("Username: " + username);
        System.out.println("Password: " + password);
    }

    /**
     * Data Provider Method (`@DataProvider`).
     * - Supplies multiple sets of username-password pairs to `method4`.
     * - TestNG automatically cycles through the data for execution.
     */
    @DataProvider(name = "getData")
    public String[][] getData() {
        return new String[][] {
            {"username1", "password1"},
            {"username2", "password2"},
            {"username3", "password3"}
        };
    }
}