package Selenuim;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

/**
 * The ScreenShot class demonstrates how to capture a screenshot
 * using Selenium WebDriver and save it to a specified location.
 */
public class ScreenShot {

    /**
     * Takes a screenshot of the currently loaded web page and saves it.
     *
     * @return The destination path where the screenshot is stored.
     * @throws IOException If there is an issue in file handling.
     */
	@Test
    public String takeScreenShot() throws IOException {

        // Initialize the Chrome WebDriver
        WebDriver driver = new ChromeDriver();

        // Implicit wait: Allows WebDriver to wait before throwing an exception
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // Maximize the browser window for better screenshot capturing
        driver.manage().window().maximize();

        // TakesScreenshot interface allows capturing the screen
        TakesScreenshot ts = ((TakesScreenshot) driver);

        // Capture screenshot and store it as a file
        File source = ts.getScreenshotAs(OutputType.FILE);

        // Define the destination file path where screenshot will be saved
        File file = new File("Project destination location");

        // Copy the screenshot file to the destination location
        FileUtils.copyFile(source, file);

        // Return the project destination location
        return System.getProperty("Project destination location");
    }
}