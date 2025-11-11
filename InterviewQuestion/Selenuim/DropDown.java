package Selenuim;

import java.time.Duration;
import java.util.List; // Correcting the import statement for List

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

/**
 * The DropDown class demonstrates handling dropdowns using Selenium WebDriver.
 * It initializes a Chrome browser session, navigates to a test page,
 * interacts with a dropdown element, and selects an option.
 */
public class DropDown {

    /**
     * This method opens a web page, identifies a dropdown menu, and interacts with it.
     */
    @Test
    public void dropdown() {
        // Initialize WebDriver for Chrome browser
        WebDriver driver = new ChromeDriver();

        // Set an implicit wait to allow elements time to load before interaction
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Maximize the browser window for better visibility
        driver.manage().window().maximize();

        // Navigate to the test dropdown page
        driver.get("https://practice.expandtesting.com/dropdown#google_vignette");

        // Locate the dropdown element using By.id
        WebElement element = driver.findElement(By.id("elementsPerPageSelect"));

        // Click on the dropdown to expand options (if needed)
        element.click();

        // Create an instance of the Select class for handling dropdown interactions
        Select select = new Select(element);

        // Deselect option by index (Incorrect method: deselectByIndex() is only for multi-select dropdowns)
        //select.selectByIndex(1); // Corrected from deselectByIndex()

        // Close the browser session
        driver.quit();
    }
}