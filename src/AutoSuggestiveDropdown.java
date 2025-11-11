/**
 * This program demonstrates how to handle an auto-suggestive dropdown using Selenium WebDriver.
 * It opens a webpage, enters a search query, retrieves available options, 
 * and selects the option that matches "India".
 * 
 * @author Aashish
 * @version 1.0
 */

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutoSuggestiveDropdown {

    public static void main(String[] args) throws InterruptedException {
        // Set the system property to specify the path to ChromeDriver executable.
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver_win32\\chromedriver.exe");

        // Initialize a new instance of Chrome WebDriver.
        WebDriver driver = new ChromeDriver();

        // Configure implicit wait for handling dynamically loaded elements.
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));

        // Open the target website.
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        // Locate the auto-suggest dropdown and enter a search term.
        driver.findElement(By.id("autosuggest")).sendKeys("ind");

        // Wait for a few seconds to allow suggestions to load.
        Thread.sleep(3000);

        // Retrieve all options available in the dropdown.
        List<WebElement> options = driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));

        // Loop through the available options.
        for (WebElement option : options) {
            // Check if the option text matches "India".
            if (option.getText().equalsIgnoreCase("India")) {
                // Click the matching option to select it.
                option.click();
                break; // Exit the loop after selecting the correct option.
            }
        }

        // Close the browser after operation is complete.
        driver.quit();
    }
}