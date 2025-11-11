import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * This program automates the selection of a specific date in a calendar widget 
 * on the Path2USA travel companions website using Selenium WebDriver.
 * 
 * It launches a browser, navigates to the site, selects the date field,
 * iterates through months until reaching May, and then selects the desired day (21st).
 * 
 * @author Aashish
 * @version 1.0
 */
public class Calender {

    public static void main(String[] args) {
        // Set the system property to specify the path to the ChromeDriver executable.
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver_win32 (1)//chromedriver.exe");

        // Initialize the Chrome WebDriver.
        ChromeDriver driver = new ChromeDriver();

        // Navigate to the target website.
        driver.get("https://www.path2usa.com/travel-companions");

        // Click the date picker field to open the calendar widget.
        driver.findElement(By.xpath(".//*[@id='travel_date']")).click();

        /**
         * Iterate through months until May is displayed in the calendar header.
         * The 'Next' button is clicked repeatedly until the required month is found.
         */
        while (!driver.findElement(By.cssSelector("[class='datepicker-days'] [class='datepicker-switch']"))
                .getText().contains("May")) {
            driver.findElement(By.cssSelector("[class='datepicker-days'] th[class='next']")).click();
        }

        // Retrieve all available days from the calendar.
        List<WebElement> dates = driver.findElements(By.className("day"));

        // Get the total number of days listed in the calendar for iteration.
        int count = dates.size();

        // Iterate through the list of days to find and select the target date (21st).
        for (int i = 0; i < count; i++) {
            String text = dates.get(i).getText(); // Extract the text of each date.

            if (text.equalsIgnoreCase("21")) { // Check if the date is "21".
                dates.get(i).click(); // Click the matching date.
                break; // Exit the loop after selecting the correct date.
            }
        }

        // Close the browser after execution.
        driver.quit();
    }
}