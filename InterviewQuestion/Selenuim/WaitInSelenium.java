package Selenuim; // Corrected package name

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * This program demonstrates different types of waits in Selenium:
 * - **Implicit Wait:** Automatically applies a wait time to all elements.
 * - **Explicit Wait:** Waits for specific conditions before proceeding.
 * - **Fluent Wait:** Custom wait mechanism with polling intervals.
 */
public class WaitInSelenium {

    public static void main(String[] args) throws InterruptedException {
        // Setup WebDriver for Chrome
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        /** 
         * IMPLICIT WAIT
         * - Sets a global wait time for all elements.
         * - If an element is not immediately available, WebDriver will wait up to 10 minutes.
         * - However, Implicit Wait is discouraged for dynamic elements as it applies everywhere.
         */
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));

        /** 
         * Finding multiple elements using XPath
         * - If the XPath is incorrect, an empty list will be returned.
         */
        List<WebElement> list = driver.findElements(By.xpath("//your-xpath-here")); // Replace with actual XPath
        
        /** 
         * EXPLICIT WAIT (WebDriverWait)
         * - Waits for specific conditions before executing the next step.
         * - More efficient than Implicit Wait for handling dynamic elements.
         */
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Waits until an element is clickable before proceeding
        wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("abc"))));

        // Waits until the element is selected
        wait.until(ExpectedConditions.elementToBeSelected(driver.findElement(By.xpath("abc"))));

        // Waits until all elements in the list become invisible
        wait.until(ExpectedConditions.invisibilityOfAllElements(list));

        // Waits until a specific element becomes invisible
        wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.xpath("abc"))));

        /** 
         * Thread.sleep (Not Recommended)
         * - Causes a fixed delay (here 3 seconds) before proceeding.
         * - Should be avoided in real automation scenarios as it is inefficient.
         */
        Thread.sleep(3000);

        /** 
         * FLUENT WAIT
         * - Waits for an element to meet a condition while checking at regular intervals.
         * - More flexible than WebDriverWait since it allows polling.
         * - Best used when the appearance time of an element is unpredictable.
         */
        FluentWait<WebDriver> fluentWait = new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(30))   // Max time before timeout
                .pollingEvery(Duration.ofSeconds(5))   // Polling interval (checks every 5 seconds)
                .ignoring(Exception.class);           // Ignores exceptions during polling
        
        // Waits until the element with XPath "abc" becomes invisible
        fluentWait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("abc")));

        // Close the browser session after execution
        driver.quit();
    }
}