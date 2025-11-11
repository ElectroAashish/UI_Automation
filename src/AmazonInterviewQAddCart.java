import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * The AmazonInterviewQAddCart class automates adding specific items to a shopping cart
 * in an online store using Selenium WebDriver.
 * 
 * The script:
 * 1. Opens the website.
 * 2. Searches for predefined items.
 * 3. Adds them to the cart.
 * 
 * Prerequisites:
 * 1. Install the Selenium WebDriver library.
 * 2. Download and configure the appropriate WebDriver for the browser.
 * 3. Update element locators if necessary based on website changes.
 *
 * Author: Aashish Yadav
 */
public class AmazonInterviewQAddCart {

    /**
     * The main method serves as the entry point for execution.
     * It initializes the WebDriver, navigates to the website, and calls the method to add items.
     *
     * @param args Command-line arguments (not used in this program)
     * @throws InterruptedException Handles thread sleep interruptions
     */
    public static void main(String[] args) throws InterruptedException {
        // Set the system property for ChromeDriver executable path
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver_win32\\chromedriver.exe");

        // Initialize WebDriver instance
        WebDriver driver = new ChromeDriver();

        // Configure implicit wait for elements to be available
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));

        // Define an array of items to be added to the cart
        String[] itemsNeeded = { "Cucumber", "Brocolli", "Beetroot" };

        // Navigate to the shopping website
        driver.get("https://rahulshettyacademy.com/seleniumPractise/");

        // Introduce a wait time to ensure elements load properly
        Thread.sleep(3000); // Consider replacing with WebDriverWait for better reliability

        // Call method to add specified items to the cart
        addItems(driver, itemsNeeded);

        // Close the WebDriver session
        driver.quit();
    }

    /**
     * Searches for specific items on the webpage and adds them to the cart.
     *
     * @param driver Selenium WebDriver instance
     * @param itemsNeeded Array of item names to be added to the cart
     */
    public static void addItems(WebDriver driver, String[] itemsNeeded) {
        int itemCount = 0; // Counter for tracking added items

        // Retrieve a list of all product names displayed on the website
        List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));

        // Iterate through each product to check if it matches the required items
        for (int i = 0; i < products.size(); i++) {

            // Extract product name (format example: "Brocolli - 1 Kg")
            String[] name = products.get(i).getText().split("-");
            String formattedName = name[0].trim(); // Get only the product name

            // Convert itemsNeeded array into a List for easy searching
            List<String> itemsNeededList = Arrays.asList(itemsNeeded);

            // Check if the extracted product name exists in the required items list
            if (itemsNeededList.contains(formattedName)) {
                itemCount++;

                // Click the "Add to Cart" button for the matched item
                driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();

                // Break out of the loop once all required items have been added
                if (itemCount == itemsNeeded.length) {
                    break;
                }
            }
        }
    }
}