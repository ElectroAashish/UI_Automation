import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * This program automates the process of adding selected items to the cart 
 * and applying a promo code on an e-commerce website using Selenium WebDriver.
 *
 * It performs the following operations:
 * 1. Initializes WebDriver and navigates to the shopping website.
 * 2. Adds specific grocery items to the cart.
 * 3. Proceeds to checkout.
 * 4. Applies a promo code and verifies the discount message using explicit waits.
 * 
 * @author Aashish
 * @version 1.0
 */

public class SynchronizationWait9 {

    public static void main(String[] args) throws InterruptedException {
        // Set system property for ChromeDriver and specify the executable path
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver_win32\\chromedriver.exe");

        // Initialize WebDriver instance using Chrome browser
        WebDriver driver = new ChromeDriver();

        // Explicit wait for certain elements to load before interaction
        WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));

        // Array containing names of items to be added to the cart
        String[] itemsNeeded = {"Cucumber", "Broccoli", "Beetroot"};

        // Navigate to the shopping website
        driver.get("https://rahulshettyacademy.com/seleniumPractise/");
        
        // Wait for items to load
        Thread.sleep(3000);

        // Call the addItems method to add selected items to the cart
        addItems(driver, itemsNeeded);

        // Click the cart icon to view added items
        driver.findElement(By.cssSelector("img[alt='Cart']")).click();

        // Click the "Proceed to Checkout" button
        driver.findElement(By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]")).click();

        // Wait until the promo code input field is visible
        w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("input.promoCode")));

        // Enter promo code in the text field
        driver.findElement(By.cssSelector("input.promoCode")).sendKeys("rahulshettyacademy");

        // Click the "Apply" button for the promo code
        driver.findElement(By.cssSelector("button.promoBtn")).click();

        // Wait until the promo confirmation message is visible
        w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")));

        // Print the promo confirmation message
        System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());

        // Close the browser after execution (best practice)
        driver.quit();
    }

    /**
     * This method searches for specific grocery items on the webpage and adds them to the cart.
     * 
     * @param driver WebDriver instance handling browser interactions.
     * @param itemsNeeded Array containing names of items to add.
     */
    public static void addItems(WebDriver driver, String[] itemsNeeded) {
        int j = 0; // Counter to track how many items have been added

        // Locate all product names displayed on the page
        List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));

        // Loop through the list of products
        for (int i = 0; i < products.size(); i++) {
            // Extract the product name by splitting it at the hyphen
            String[] name = products.get(i).getText().split("-");
            String formattedName = name[0].trim(); // Remove extra spaces

            // Convert the itemsNeeded array into a List for easy comparison
            List<String> itemsNeededList = Arrays.asList(itemsNeeded);

            // Check if the formatted name exists in the list of required items
            if (itemsNeededList.contains(formattedName)) {
                j++; // Increment counter
                
                // Click the "Add to Cart" button for the matching product
                driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();

                // Break the loop once all required items have been added
                if (j == itemsNeeded.length) {
                    break;
                }
            }
        }
    }
}