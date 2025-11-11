import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/**
 * RetryAnalyzer implementation to automatically retry failed test cases in TestNG.
 * This class implements the IRetryAnalyzer interface and allows failed test cases 
 * to be re-executed up to a specified maximum retry count.
 */
public class RetryAnalyzer implements IRetryAnalyzer {
    
    int retryCount = 0;  // Tracks the number of retries
    int maxRetryCount = 2; // Maximum number of retry attempts allowed

    /**
     * This method is invoked for every failed test case.
     * If the number of retries is less than the maxRetryCount, the test will be retried.
     *
     * @param result The ITestResult object that holds information about the test method.
     * @return true if the test should be retried, false otherwise.
     */
    @Override
    public boolean retry(ITestResult result) {
        if (retryCount < maxRetryCount) {
            retryCount++;  // Increment retry count
            return true;   // Retry the test case
        }
        return false; // Stop retrying once maxRetryCount is reached
    }
}