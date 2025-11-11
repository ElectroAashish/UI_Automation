package Selenuim;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Iterator;
import java.util.Set;

public class WindowsPopUps {

	public class HandlePopupWindow {
	    public static void main(String[] args) throws InterruptedException {
	        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demo.guru99.com/popup.php"); // Sample site with pop-up

	        // Click the link that opens a pop-up window
	        WebElement clickHere = driver.findElement(By.linkText("Click Here"));
	        clickHere.click();

	        // Store the main window handle
	        String mainWindow = driver.getWindowHandle();

	        // Get all window handles
	        Set<String> allWindows = driver.getWindowHandles();
	        Iterator<String> iterator = allWindows.iterator();

	        while (iterator.hasNext()) {
	            String childWindow = iterator.next();
	            if (!mainWindow.equals(childWindow)) {
	                driver.switchTo().window(childWindow);
	                System.out.println("Pop-up Title: " + driver.getTitle());

	                // Perform actions in the pop-up
	                WebElement emailField = driver.findElement(By.name("emailid"));
	                emailField.sendKeys("test@example.com");
	                driver.findElement(By.name("btnLogin")).click();

	                driver.close(); // Close the pop-up
	            }
	        }

	        // Switch back to the main window
	        driver.switchTo().window(mainWindow);
	        System.out.println("Back to Main Window: " + driver.getTitle());

	        driver.quit();
	    }
	}

}
