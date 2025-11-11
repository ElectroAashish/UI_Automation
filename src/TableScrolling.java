import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * This program demonstrates how to retrieve table data from a web page 
 * using Selenium WebDriver in Java.
 * It locates a table element by its ID and extracts row and column information.
 * 
 * Author: Aashish
 * Date: 10-Apr-2025
 */

public class TableScrolling {

    public static void main(String[] args) {

        // Set the path for the ChromeDriver executable
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver_win32 (1)//chromedriver.exe");

        // Initialize a new Chrome browser instance
        WebDriver driver = new ChromeDriver();

        // Navigate to the practice page containing the table
        driver.get("http://qaclickacademy.com/practice.php");

        // Locate the table element using its ID attribute
        WebElement table = driver.findElement(By.id("product"));

        // Retrieve and print the total number of rows in the table
        int rowCount = table.findElements(By.tagName("tr")).size();
        System.out.println("Total Rows in Table: " + rowCount);

        // Retrieve and print the number of columns in the first row (header row)
        int columnCount = table.findElements(By.tagName("tr")).get(0).findElements(By.tagName("th")).size();
        System.out.println("Total Columns in Header Row: " + columnCount);

        // Retrieve the third row (index 2) and extract its column data
        List<WebElement> secondRowData = table.findElements(By.tagName("tr")).get(2).findElements(By.tagName("td"));

        // Print the text content of each cell in the selected row
        System.out.println("Data from Row 3, Column 1: " + secondRowData.get(0).getText());
        System.out.println("Data from Row 3, Column 2: " + secondRowData.get(1).getText());
        System.out.println("Data from Row 3, Column 3: " + secondRowData.get(2).getText());

        // Close the browser instance
        driver.quit();
    }
}