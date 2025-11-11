import java.util.Set;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * WindowHandle Class
 * 
 * This program demonstrates handling multiple browser windows using Selenium WebDriver.
 * It clicks on a link that opens a new window, extracts text (email ID), 
 * and switches back to the parent window to enter the extracted email in the username field.
 * 
 * Author: Aashish
 * Date: 10-Apr-2025
 */

public class WindowHandle {

    public static void main(String[] args) {

        // Set the system property for ChromeDriver
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver_win32\\chromedriver.exe");

        // Initialize a new Chrome browser instance
        WebDriver driver = new ChromeDriver();

        // Implicit wait to manage dynamic elements (commented, not recommended for precise waits)
        // driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);

        // Navigate to the login page
        driver.get("https://rahulshettyacademy.com/loginpagePractise/#");

        // Click the blinking text link that opens a new browser window
        driver.findElement(By.cssSelector(".blinkingText")).click();

        // Capture all open window handles
        Set<String> windows = driver.getWindowHandles(); // Stores [parentId, childId]

        // Create an iterator to cycle through window handles
        Iterator<String> it = windows.iterator();

        // Retrieve parent window handle
        String parentId = it.next();

        // Retrieve child window handle
        String childId = it.next();

        // Switch to child window
        driver.switchTo().window(childId);

        // Retrieve and print the text content from the child window
        String messageText = driver.findElement(By.cssSelector(".im-para.red")).getText();
        System.out.println("Message from Child Window: " + messageText);

        // Extract the email ID from the retrieved text
        String emailId = messageText.split("at")[1].trim().split(" ")[0];

        // Switch back to the parent window
        driver.switchTo().window(parentId);

        // Enter the extracted email ID into the username field
        driver.findElement(By.id("username")).sendKeys(emailId);

        // Close the browser instance
        driver.quit();
    }
}