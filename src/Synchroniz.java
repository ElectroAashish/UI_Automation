import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * This program automates hotel search functionality on a travel website 
 * using Selenium WebDriver.
 *
 * It performs the following operations:
 * 1. Navigates to the travel website.
 * 2. Enters the destination in the search field.
 * 3. Selects the travel date and submits the search.
 * 4. Waits until search results load and selects the first hotel option.
 *
 * @author Aashish
 * @version 1.0
 */

public class Synchroniz {

    public static void main(String[] args) throws InterruptedException {
        // Set system property for ChromeDriver and specify the executable path
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver_win32\\chromedriver.exe");

        // Initialize WebDriver instance using Chrome browser
        WebDriver driver = new ChromeDriver();

        // Navigate to the target travel website
        driver.get("https://alaskatrips.poweredbygps.com/g/pt/hotels?MDPCID=ALASKA-US.TPS.BRAND.hotels.HOTEL");

        // Locate the destination input field and enter "nyc"
        driver.findElement(By.id("H-destination")).sendKeys("nyc");

        // Simulate pressing the TAB key to move to the next field
        driver.findElement(By.id("H-destination")).sendKeys(Keys.TAB);

        // Press ENTER to submit the search query
        driver.findElement(By.id("H-fromDate")).sendKeys(Keys.ENTER);

        // Explicit wait to ensure search results load before clicking
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(20));
        w.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@id='resultsContainer']/section/article[1]")));

        // Click the first available hotel result
        driver.findElement(By.xpath("//div[@id='resultsContainer']/section/article[1]")).click();

        // Close the browser after execution (best practice)
        driver.quit();
    }
}