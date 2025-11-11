/**
 * Selenium script to fetch the names and count of available trains for specific locations
 * from a train booking website.
 *
 * Prerequisites:
 * 1. Install the Selenium WebDriver library in your project.
 * 2. Download and configure the appropriate WebDriver executable for your browser.
 * 3. Replace placeholder values (e.g., element locators and website URL) with actual values.
 *
 * Author: Aashish Yadav
 */

package DownloadUploadFile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.List;

public class TrainBookingAutomation {

    public static void main(String[] args) {

        // Step 1: Set the path for the Chrome WebDriver (Update this path as per your system)
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver-win64\\chromedriver.exe");

        // Step 2: Initialize Chrome WebDriver
        WebDriver driver = new ChromeDriver();

        try {
            // Step 3: Open the IRCTC train booking website
            driver.get("https://www.irctc.co.in/nget/train-search"); // Update with actual website URL
            driver.manage().window().maximize(); // Maximize browser window

            // Step 4: Enter source location
            WebElement sourceInput = driver.findElement(By.className(
                    "ng-tns-c57-8 ui-inputtext ui-widget ui-state-default ui-corner-all ui-autocomplete-input ng-star-inserted"
            )); // Ensure correct locator for source field
            sourceInput.clear();
            sourceInput.sendKeys("Mumbai"); // Replace with actual source location

            // Step 5: Enter destination location
            WebElement destinationInput = driver.findElement(By.id("destination_location")); // Update locator if necessary
            destinationInput.clear();
            destinationInput.sendKeys("Delhi"); // Replace with actual destination location

            // Step 6: Click on the search button
            WebElement searchButton = driver.findElement(By.id("search_trains")); // Ensure correct button locator
            searchButton.click();

            // Step 7: Wait for results to load
            Thread.sleep(5000); // Consider using WebDriverWait instead of Thread.sleep for better reliability

            // Step 8: Retrieve train names from the search results
            List<WebElement> trainElements = driver.findElements(By.className("train_name")); // Ensure correct locator
            int trainCount = trainElements.size(); // Count the number of available trains

            // Step 9: Print train names and count to the console
            System.out.println("Train Names:");
            for (WebElement train : trainElements) {
                System.out.println(train.getText()); // Fetch and print each train name
            }
            System.out.println("\nTotal Number of Trains Available: " + trainCount);

        } catch (Exception e) {
            // Handle errors gracefully by printing an error message
            System.out.println("An error occurred: " + e.getMessage());
        } finally {
            // Step 10: Close the browser session
            driver.quit();
        }
    }
}