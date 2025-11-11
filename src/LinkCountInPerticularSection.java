import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * This program automates the process of counting and interacting with links 
 * within a webpage using Selenium WebDriver.
 *
 * It performs the following operations:
 * 1. Counts the total number of links on the page.
 * 2. Limits WebDriver scope to only the footer section and counts its links.
 * 3. Further narrows scope to a column in the footer and counts its links.
 * 4. Opens each link in a new tab and retrieves the page titles.
 * 
 * @author Aashish
 * @version 1.0
 */

public class LinkCountInPerticularSection {

    public static void main(String[] args) throws InterruptedException {
        // Set system property for ChromeDriver and specify the executable path
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver_win32\\chromedriver.exe");

        // Initialize WebDriver instance using Chrome browser
        WebDriver driver = new ChromeDriver();

        // Navigate to the target website
        driver.get("http://qaclickacademy.com/practice.php");

        // 1. Get the total count of links on the entire page
        System.out.println("Total links on the page: " + driver.findElements(By.tagName("a")).size());

        // 2. Restrict WebDriver scope to footer section (using its ID)
        WebElement footerdriver = driver.findElement(By.id("gf-BIG")); // Locates the footer area

        // Get the count of links present inside the footer section
        System.out.println("Links in the footer section: " + footerdriver.findElements(By.tagName("a")).size());

        // 3. Further limit WebDriver scope to only the first column in the footer
        WebElement coloumndriver = footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));

        // Get the count of links present inside the first column of the footer
        System.out.println("Links in the first column of the footer: " + coloumndriver.findElements(By.tagName("a")).size());

        // 4. Click each link in the column and check if the pages open in new tabs
        for (int i = 1; i < coloumndriver.findElements(By.tagName("a")).size(); i++) {

            // Generates a key combination: Ctrl + Enter to open links in new tabs
            String clickOnLinkTab = Keys.chord(Keys.CONTROL, Keys.ENTER);

            // Opens the link in a new tab
            coloumndriver.findElements(By.tagName("a")).get(i).sendKeys(clickOnLinkTab);
            Thread.sleep(5000); // Delay to allow the new page to load
        }

        // Retrieve all window handles (tabs opened) and switch between them
        Set<String> windows = driver.getWindowHandles();
        Iterator<String> it = windows.iterator();

        while (it.hasNext()) {
            driver.switchTo().window(it.next()); // Switch to next tab
            System.out.println("Page Title: " + driver.getTitle()); // Print the page title
        }

        // Close the browser after execution
        driver.quit();
    }
}