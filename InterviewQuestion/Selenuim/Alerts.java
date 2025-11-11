package Selenuim;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Alerts {

    // Test method to demonstrate alert handling in Selenium WebDriver using TestNG
    @Test
    public static void Alert() {
        // Sets up ChromeDriver automatically (no need to manually manage binary paths)
        WebDriverManager.chromedriver().setup();
        
        // Launches Chrome browser
        WebDriver driver = new ChromeDriver();
        
        // Navigates to the desired page that triggers a JavaScript alert
        driver.get("https://example.com");

        // Switches the driver's context to the alert pop-up
        Alert alert = driver.switchTo().alert();

        // Accepts the alert (equivalent to clicking "OK")
        alert.accept();

        // Dismisses the alert (equivalent to clicking "Cancel")
        alert.dismiss();

        // Retrieves and returns the message displayed in the alert
        String alertMessage = alert.getText();

        // Sends text input to a prompt alert (null should be replaced with actual input)
        alert.sendKeys("Sample input");

        // Optional: Print the alert text to console for verification
        System.out.println("Alert message: " + alertMessage);
    }
}