import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

/**
 * UpdatedDropdown Class
 * 
 * This program automates the selection of a dropdown element for passenger count
 * using Selenium WebDriver. It increases the number of adult passengers to 5
 * and validates the selected value.
 * 
 * Author: Aashish
 * Date: 10-Apr-2025
 */

public class UpdatedDropdown {

    public static void main(String[] args) throws InterruptedException {

        // Initialize a new Chrome browser instance
        WebDriver driver = new ChromeDriver();

        // Set an implicit wait to handle dynamic elements
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));

        // Navigate to the dropdown practice page
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        // Click on the passenger selection dropdown to open the options menu
        driver.findElement(By.id("divpaxinfo")).click();

        // Adding a temporary wait to ensure dropdown loads (Thread.sleep is not recommended, better to use explicit waits)
        Thread.sleep(2000L);

        // Print the initial passenger selection before incrementing
        System.out.println("Before selection: " + driver.findElement(By.id("divpaxinfo")).getText());
        
        /*int i=1;

		while(i<5)

		{

		driver.findElement(By.id("hrefIncAdt")).click();//4 times

		i++;

		}*/
        

        // Increase adult passenger count to 5 by clicking the increment button 4 times
        for (int i = 1; i < 5; i++) {
            driver.findElement(By.id("hrefIncAdt")).click();
        }

        // Close the passenger selection popup
        driver.findElement(By.id("btnclosepaxoption")).click();

        // Validate if the updated selection reflects 5 Adult passengers
        Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "5 Adult", "Passenger count mismatch!");

        // Print the updated passenger selection
        System.out.println("After selection: " + driver.findElement(By.id("divpaxinfo")).getText());

        // Close the browser instance to free up resources
        driver.quit();
    }
}