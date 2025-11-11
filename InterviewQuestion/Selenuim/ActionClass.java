package Selenuim;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ActionClass {

	    public static void main(String[] args) {
	    	
	    	WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.manage().window().maximize();
	        driver.get("https://example.com");

	        Actions actions = new Actions(driver);

	        WebElement element = driver.findElement(By.id("exampleElement"));

	        // Perform mouse hover
	        actions.moveToElement(element).perform();

	        // Perform right-click (context click)
	        actions.contextClick(element).perform();

	        actions.doubleClick(element).perform();

	        WebElement source = driver.findElement(By.id("dragSource"));
	        WebElement target = driver.findElement(By.id("dropTarget"));
	        actions.dragAndDrop(source, target).perform();

	        // Perform click and hold, then release
	        actions.clickAndHold(source).moveToElement(target).release().perform();

	        // Perform keyboard actions
	        actions.sendKeys("Hello Selenium").perform();
	    }
}
