import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * This program demonstrates various Selenium locators to interact with 
 * a login and password reset functionality on the Rahul Shetty Academy practice website.
 *
 * It performs the following operations:
 * 1. Navigates to the website and prints the current URL and title.
 * 2. Attempts login with incorrect credentials and captures the error message.
 * 3. Navigates to the "Forgot Password" page and enters recovery details.
 * 4. Resets the password and retrieves the confirmation message.
 * 5. Returns to the login page, enters credentials, clicks a checkbox, and attempts login again.
 * 
 * @author Aashish
 * @version 1.0
 */

public class Locators {

    public static void main(String[] args) {
        // Set system property for ChromeDriver and specify the executable path
        System.setProperty("webdriver.chrome.driver", "D:\\JAVA_Aashish\\chromedriver_win32 (1)//chromedriver.exe");

        // Initialize WebDriver instance using Chrome browser
        WebDriver driver = new ChromeDriver();

        // Set implicit wait to handle dynamically loaded elements
        driver.manage().timeouts().implicitlyWait(Duration.ofMinutes(10));

        // Navigate to the target website
        driver.get("https://rahulshettyacademy.com/locatorspractice/");

        // Print the current URL of the webpage
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // Print the title of the webpage
        System.out.println("Page Title: " + driver.getTitle());

        // Locate username field and enter "Aashish"
        driver.findElement(By.id("inputUsername")).sendKeys("Aashish");

        // Locate password field and enter "Yadav"
        driver.findElement(By.name("inputPassword")).sendKeys("Yadav");

        // Click the sign-in button
        driver.findElement(By.className("signInBtn")).click();

        // Capture and print the error message displayed on invalid login attempt
        System.out.println("Login Error Message: " + driver.findElement(By.cssSelector("p.error")).getText());

        // Click "Forgot your password?" link to navigate to the password reset page
        driver.findElement(By.linkText("Forgot your password?")).click();

        // Enter recovery details (Name, Email, and Phone Number)
        driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Aashish");
        driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("electro158@gmail.com");

        // Clear any existing input and re-enter the email address
        driver.findElement(By.xpath("//input[@type='text'][2]")).clear();
        driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("electro158@gmail.com");

        // Enter phone number in the reset password form
        driver.findElement(By.xpath("//form/input[3]")).sendKeys("9131452104");

        // Click the reset password button
        driver.findElement(By.cssSelector(".reset-pwd-btn")).click();

        // Capture and print the reset password confirmation message
        System.out.println("Reset Password Message: " + driver.findElement(By.cssSelector("form p")).getText());

        // Click "Go to Login" button to return to the login page
        driver.findElement(By.className("go-to-login-btn")).click();

        // Re-enter credentials for login attempt
        driver.findElement(By.id("inputUsername")).sendKeys("Aashish");
        driver.findElement(By.name("inputPassword")).sendKeys("Yadav");

        // Click the checkbox for "Remember Me" option
        driver.findElement(By.xpath("//label[@for='chkboxOne']")).click();

        // Click the sign-in button again
        driver.findElement(By.className("signInBtn")).click();

        // Close the browser after execution (best practice)
        driver.quit();
    }
}