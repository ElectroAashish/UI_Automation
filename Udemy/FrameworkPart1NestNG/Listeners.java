package FrameworkPart1NestNG;

// Importing necessary TestNG listener-related classes
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * Listeners Class - Implements ITestListener to track test execution events.
 * This class provides custom actions for test start, success, failure, and skipping.
 */
public class Listeners implements ITestListener {

    /**
     * Triggered when a test method starts execution.
     * @param result The result object containing details of the test method.
     */
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + result.getName());
    }

    /**
     * Triggered when a test method completes successfully.
     * @param result The result object containing details of the test method.
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + result.getName());
    }

    /**
     * Triggered when a test method fails.
     * @param result The result object containing details of the test method.
     * This can be extended to take screenshots or log errors.
     */
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test Failed: " + result.getName());
    }

    /**
     * Triggered when a test method is skipped.
     * @param result The result object containing details of the test method.
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test Skipped: " + result.getName());
    }

    /**
     * Triggered when the test execution starts.
     * @param context The test context containing details of the suite/test execution.
     */
    @Override
    public void onStart(ITestContext context) {
        System.out.println("Test Execution Started: " + context.getName());
    }

    /**
     * Triggered when all test execution finishes.
     * @param context The test context containing details of the suite/test execution.
     */
    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Test Execution Finished: " + context.getName());
    }
}