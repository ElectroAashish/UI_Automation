import java.time.Duration; 
import org.openqa.selenium.WebDriver; 
import org.openqa.selenium.chrome.ChromeDriver; 
import org.testng.annotations.BeforeTest; 
import org.testng.annotations.Test; 
import com.aventstack.extentreports.ExtentReports; 
import com.aventstack.extentreports.ExtentTest; 
import com.aventstack.extentreports.reporter.ExtentSparkReporter; 

public class ExtentReportTestNGListener { 
    
    // Global variable to store ExtentReports instance
    ExtentReports extent;

    /**
     * @BeforeTest - Setup method to initialize ExtentReports
     * This method will configure and create the ExtentReports instance before running the tests.
     */
    @BeforeTest
    public void extentReport() {
        
        // Define the path where the HTML report file will be generated
        String path = System.getProperty("user.dir") + "\\Report\\index.html"; 
        
        // Initialize the ExtentSparkReporter with the file path
        ExtentSparkReporter reporter = new ExtentSparkReporter(path);
        
        // Configure report properties: Name & Title
        reporter.config().setReportName("Web Automation"); // Sets the report name
        reporter.config().setDocumentTitle("Automation"); // Sets the document title
        
        // Initialize ExtentReports and attach the SparkReporter for reporting
        extent = new ExtentReports();
        extent.attachReporter(reporter);
        
        // Set system details in the test report (useful for tracking execution environment)
        extent.setSystemInfo("Tester", "Aashish Yadav");
    }

    /**
     * @Test - First test case (test1)
     * This test initializes WebDriver, navigates to a sample webpage, and generates a report entry.
     */
    @Test
    public void test1() {
        
        // Create a new test entry in the extent report
        extent.createTest("test1"); 

        // Initialize WebDriver (Chrome)
        WebDriver driver = new ChromeDriver();
        
        // Apply an implicit wait to allow page elements to load
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
        
        // Maximize the browser window for better visibility
        driver.manage().window().maximize(); 
        
        // Navigate to the target webpage for dropdown interaction testing
        driver.get("https://practice.expandtesting.com/dropdown#google_vignette"); 
        
        // Flush the extent report to ensure test results are saved
        extent.flush(); 
    }

    /**
     * @Test - Second test case (test2)
     * This test logs a failure message in the report and performs the same browser actions as test1.
     */
    @Test
    public void test2() {
        
        // Create a new test entry in the extent report
        ExtentTest test = extent.createTest("test2"); 

        // Initialize WebDriver (Chrome)
        WebDriver driver = new ChromeDriver();
        
        // Apply an implicit wait to allow elements to load before interacting with them
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); 
        
        // Maximize the browser window
        driver.manage().window().maximize(); 
        
        // Navigate to the target webpage
        driver.get("https://practice.expandtesting.com/dropdown#google_vignette"); 
        
        // Log a failure intentionally in the test report for demonstration
        test.fail("Forcefully failed"); 
        
        // Flush the extent report to ensure the logged failure is recorded
        extent.flush(); 
    }
}