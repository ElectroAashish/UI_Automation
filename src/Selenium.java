import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * This program automates the login process for Facebook using Selenium WebDriver.
 *
 * It performs the following steps:
 * 1. Navigates to Facebook's login page.
 * 2. Prints the current page URL and title.
 * 3. Enters incorrect login credentials.
 * 4. Attempts to sign in.
 * 5. Retrieves and prints the login error message displayed.
 *
 * @author Aashish
 * @version 1.0
 */

public class Selenium {

    public static void main(String[] args) {
        // Set system property for ChromeDriver and specify the executable path
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver_win32\\chromedriver.exe");
        
		//chromeDriver driver = new chromeDriver;
		//WebDriver driver = new ChromeDriver();
		//WebDriver driver = new FirefoxDriver();

        // Initialize WebDriver instance using Chrome browser
        WebDriver driver = new ChromeDriver();

        // Navigate to Facebook login page
        driver.get("https://www.facebook.com/login/");

        // Print the current URL of the webpage
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Print the title of the webpage
        System.out.println("Page Title: " + driver.getTitle());

        // Locate username field and enter incorrect email
        driver.findElement(By.id("email")).sendKeys("erjeer");

        // Locate password field and enter incorrect password
        driver.findElement(By.id("pass")).sendKeys("duhfeir");

        // Click the login button to attempt authentication
        driver.findElement(By.className("_42ft")).click();

        // Capture and print the login error message displayed
        System.out.println("Login Error Message: " + driver.findElement(By.cssSelector("div._9ay7")).getText());

        // Close the browser after execution (best practice)
        driver.quit();
    }
}