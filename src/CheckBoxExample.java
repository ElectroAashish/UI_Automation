import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * This program automates checkbox interactions on the Rahul Shetty Academy practice website 
 * using Selenium WebDriver. 
 * 
 * It selects and deselects a checkbox, verifies its selection state, checks another checkbox, 
 * and retrieves the total count of checkbox elements.
 * 
 * @author Aashish
 * @version 1.0
 */

public class CheckBoxExample {

    public static void main(String[] args) {
        // Set system property for ChromeDriver
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver_win32\\chromedriver.exe");

        // Initialize WebDriver with Chrome browser instance
        WebDriver driver = new ChromeDriver();

        // Set implicit wait time to handle dynamically loaded elements
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));

        // Navigate to the website
        driver.get("https://rahulshettyacademy.com/AutomationPractice/");

        // Locate and click on the first checkbox option
        driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).click();

        // Verify if the checkbox is selected and print result
        System.out.println(driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).isSelected());

        // Click the checkbox again to deselect it
        driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).click();

        // Verify and print the checkbox selection state after deselection
        System.out.println(driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).isSelected());

        // Check if another checkbox (Option 2) is selected and print result
        System.out.println(driver.findElement(By.xpath("//input[@id='checkBoxOption2']")).isSelected());

        // Retrieve and print the total size/count of checkboxes on the page
        System.out.println(driver.findElement(By.cssSelector("input[type='checkbox']")).getSize());

        // Close the browser after execution
        driver.quit();
    }
}