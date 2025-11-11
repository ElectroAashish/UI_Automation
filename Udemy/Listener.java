import org.testng.ITestListener;
import org.testng.ITestResult;

/**
 * The Listener class implements the ITestListener interface from TestNG.
 * It allows us to track test execution events such as test start, success, failure, and skipping.
 * These methods can be used to log results, generate reports, or take specific actions based on test outcomes.
 */
public class Listener implements ITestListener {

    /**
     * Called when a test starts execution.
     * @param result contains metadata about the test method being executed.
     */
    @Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test started: " + result.getName());
    }

    /**
     * Called when a test method completes successfully.
     * @param result contains metadata about the test method that passed.
     * write method for test logs, report..etc.
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test passed: " + result.getName());
    }

    /**
     * Called when a test method fails during execution.
     * @param result contains metadata about the test method that failed.
     *  write method for test logs, report, screenshot of error, error msg, etc.
     */
    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test failed: " + result.getName());
    }

    /**
     * Called when a test method is skipped (not executed due to dependencies or failures).
     * @param result contains metadata about the test method that was skipped.
     * write method for test logs, report, screenshot of error, error msg, etc.
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test skipped: " + result.getName());
    }
}