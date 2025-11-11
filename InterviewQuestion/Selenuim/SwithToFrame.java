package Selenuim;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SwithToFrame {
	
	/*- By index
	- By name or ID
	- By WebElement*/


	public class FrameSwitchingDemo {
	    public static void main(String[] args) {
	        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://example.com"); // Replace with your actual URL

	        // 1. Switch to frame by index
	        driver.switchTo().frame(0);
	        System.out.println("Switched to frame by index");
	        driver.switchTo().defaultContent(); // Back to main page

	        // 2. Switch to frame by name or ID
	        driver.switchTo().frame("frameNameOrId"); // Replace with actual name or ID
	        System.out.println("Switched to frame by name or ID");
	        driver.switchTo().defaultContent();

	        // 3. Switch to frame by WebElement
	        WebElement frameElement = driver.findElement(By.xpath("//iframe[@id='frameId']")); // Adjust locator
	        driver.switchTo().frame(frameElement);
	        System.out.println("Switched to frame by WebElement");

	        // 4. Switch to parent frame (if nested)
	        driver.switchTo().parentFrame();
	        System.out.println("Switched to parent frame");

	        // 5. Switch back to main content
	        driver.switchTo().defaultContent();
	        System.out.println("Switched back to main content");

	        driver.quit();
	    }
	}

}
