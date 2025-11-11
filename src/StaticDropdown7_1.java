import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

/**
 * This program demonstrates how to handle a static dropdown menu using Selenium WebDriver.
 * A static dropdown is implemented using the HTML <select> tag and allows users to select an option.
 * 
 * The program performs the following operations:
 * 1. Initializes the WebDriver and navigates to the target webpage.
 * 2. Locates the dropdown element using its ID.
 * 3. Selects different currency options using three different selection methods.
 * 4. Retrieves and prints the currently selected option after each selection.
 * 
 * @author Aashish
 * @version 1.0
 */

public class StaticDropdown7_1 {

    public static void main(String[] args) {
        // Set system property for ChromeDriver and specify the executable path
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver_win32\\chromedriver.exe");

        // Initialize WebDriver instance using Chrome browser
        WebDriver driver = new ChromeDriver();

        // Set implicit wait time to handle dynamically loaded elements
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));

        // Navigate to the target website
        driver.get("https://rahulshettyacademy.com/dropdownsPractise/");

        // Locate the static dropdown element by its ID
        WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));

        // Initialize Select class to interact with the dropdown
        Select dropdown = new Select(staticDropdown);

        // Select the 4th option in the dropdown using index (index starts at 0)
        dropdown.selectByIndex(3);
        System.out.println("Selected currency: " + dropdown.getFirstSelectedOption().getText());

        // Select the "INR" currency by its visible text
        dropdown.selectByVisibleText("INR");
        System.out.println("Selected currency: " + dropdown.getFirstSelectedOption().getText());

        // Select the "AED" currency by its value attribute
        dropdown.selectByValue("AED");
        System.out.println("Selected currency: " + dropdown.getFirstSelectedOption().getText());

        // Close the browser after execution (best practice)
        driver.quit();
    }
}