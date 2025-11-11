package WindowsPopusFileUploading;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * The WindwAuthenticationPops class automates handling basic authentication pop-ups 
 * in a web application using Selenium WebDriver.
 * 
 * Basic authentication requires credentials to be passed in the URL in the format:
 * https://username:password@domain.com
 * 
 * Prerequisites:
 * 1. Install the Selenium WebDriver library in your project.
 * 2. Download and configure the appropriate WebDriver executable for your browser.
 * 3. Ensure the website supports basic authentication using embedded credentials in the URL.
 *
 * Author: Aashish Yadav
 */
public class WindwAuthenticationPops {

    /**
     * The main method executes the Selenium script to handle basic authentication pop-ups.
     * 
     * @param args Command-line arguments (not used in this script)
     * @throws InterruptedException Handles thread sleep interruptions
     */
    public static void main(String[] args) throws InterruptedException {

        // Step 1: Set the system property to specify the path of the ChromeDriver executable
        System.setProperty("webdriver.chrome.driver",
                "D:\\JAVA_Aashish\\chromedriver-win64\\chromedriver.exe");

        // Step 2: Initialize the Chrome WebDriver instance
        WebDriver driver = new ChromeDriver();

        // Step 3: Navigate to the website using embedded basic authentication credentials
        // Format: https://username:password@domain.com
        driver.get("https://admin:admin@the-internet.herokuapp.com/");

        /*
         * Step 4: Optional wait to allow page elements to load
         * Instead of Thread.sleep, using WebDriverWait is recommended for better reliability.
         */
        // Thread.sleep(500); // Uncomment if needed for static wait

        // Step 5: Locate the "Basic Auth" link using its text and click on it
        driver.findElement(By.linkText("Basic Auth")).click();

        /*
         * Additional steps can be added here based on test requirements, such as:
         * - Verifying authentication success
         * - Extracting text from the next page
         * - Performing further interactions
         */

        // Step 6: Close the browser session
        driver.quit();
    }
}