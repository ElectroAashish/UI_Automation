package DownloadUploadFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

/**
 * The DownloadUploadFile2 class automates downloading, modifying, and uploading an Excel file
 * using Selenium WebDriver and Apache POI.
 */
public class DownloadUploadFile2 {

    public static void main(String[] args) throws IOException {

        // Define variables for fruit name and updated price value
        String fruitName = "Apple";
        String updatedValue = "603";
        String fileName = "C:\\Users\\AASHISH\\Downloads\\download.xlsx";

        // Initialize WebDriver and configure implicit wait
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(7));

        // Open webpage containing file upload/download functionality
        driver.get("https://rahulshettyacademy.com/upload-download-test/index.html");

        // Step 1: Download the Excel file
        driver.findElement(By.cssSelector("#downloadButton")).click();

        /*
         * Step 2: Modify Excel file - Uncomment the below section to enable Excel editing
         * - Find the column index for "Price"
         * - Find the row index for "Apple"
         * - Update the Excel file with new data
         */
        // int col = getColumnNumber(fileName, "Price");
        // int row = getRowNumber(fileName, "Apple");
        // Assert.assertTrue(updateCell(fileName, row, col, updatedValue));

        // Step 3: Upload the modified Excel file
        WebElement upload = driver.findElement(By.cssSelector("input[type='file']"));
        upload.sendKeys(fileName);

        // Step 4: Verify success message after uploading
        By toastLocator = By.cssSelector(".Toastify__toast-body div:nth-child(2)");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(toastLocator));

        // Get and print success message
        String toastText = driver.findElement(toastLocator).getText();
        System.out.println("Upload Confirmation: " + toastText);
        Assert.assertEquals("Updated Excel Data Successfully.", toastText);

        // Wait for message to disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(toastLocator));

        // Step 5: Validate updated data in the web table
        String priceColumn = driver.findElement(By.xpath("//div[text()='Price']")).getAttribute("data-column-id");
        String actualPrice = driver.findElement(By.xpath("//div[text()='" + fruitName +
                "']/parent::div/parent::div/div[@id='cell-" + priceColumn + "-undefined']")).getText();

        System.out.println("Updated Price in Web Table: " + actualPrice);
        Assert.assertEquals(updatedValue, actualPrice);
        
        // Close the WebDriver session
        driver.quit();
    }
}