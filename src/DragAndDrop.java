import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * This program demonstrates launching a webpage using Selenium WebDriver.
 * Although it initializes the browser session and navigates to the webpage, 
 * it currently does not perform a drag-and-drop operation. 
 * Additional functionality can be added later.
 * 
 * @author Aashish
 * @version 1.0
 */

public class DragAndDrop {

    public static void main(String[] args) throws InterruptedException {
        // Set system property for ChromeDriver and specify the executable path
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver-win64\\chromedriver-win64//chromedriver.exe");

        // Initialize WebDriver instance using Chrome browser
        WebDriver driver = new ChromeDriver();

        // Set implicit wait to handle dynamically loaded elements
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));

        // Navigate to the target website
        driver.get("https://rahulshettyacademy.com/locatorspractice/");

        // Wait for 10 seconds to allow the page to load completely
        Thread.sleep(10000);

        // Close the browser after execution (best practice)
        driver.quit();
    }
}