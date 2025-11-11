package Selenuim;  // Package declaration

import org.openqa.selenium.By;  // Importing By class to locate elements
import org.openqa.selenium.WebDriver;  // Importing WebDriver interface
import org.openqa.selenium.WebElement;  // Importing WebElement class for UI elements
import org.openqa.selenium.chrome.ChromeDriver;  // Importing ChromeDriver for browser automation
import org.openqa.selenium.support.ui.Select;  // Importing Select class for handling dropdowns
import org.testng.annotations.Test;  // Importing Test annotation for TestNG execution

import java.time.Duration;  // Importing Duration class for time settings
import java.util.List;  // Importing List class to store multiple dropdown options

/**
 * The DropdownHandler class demonstrates how to handle dropdowns using Selenium WebDriver in Java.
 * It initializes a browser, navigates to a webpage, interacts with a dropdown menu, prints available options, and selects one.
 */
public class DropdownHandler {

    /**
     * The main test method to handle dropdown selection.
     * Uses Selenium WebDriver to navigate to a webpage and interact with a dropdown list.
     */
    @Test
    public void main() {
        // Initialize WebDriver for Chrome browser
        WebDriver driver = new ChromeDriver();

        // Implicit wait to allow elements to load before interacting
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Maximizing browser window for better visibility
        driver.manage().window().maximize();

        // Open the target webpage
        driver.get("https://the-internet.herokuapp.com/");

        // Locate and click the link to open the dropdown page
        driver.findElement(By.xpath("//a[@href='/dropdown']")).click();

        // Locate the dropdown element using its ID
        WebElement dropdownElement = driver.findElement(By.id("dropdown"));

        // Create a Select object to interact with the dropdown
        Select dropdown = new Select(dropdownElement);

        // Retrieve all available options in the dropdown
        List<WebElement> options = dropdown.getOptions();

        // Loop through the options and print each one
        for (WebElement option : options) {
            System.out.println(option.getText());  // Display dropdown items
        }

        // Select the second option (index starts from 0)
        if (options.size() > 1) {
            dropdown.selectByIndex(1);
        }

        // Close the browser (commented for testing)
        // driver.quit();
    }
}