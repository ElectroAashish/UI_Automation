import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TrainInterview {
	 
	public static void main(String[] args) throws InterruptedException {
		
	
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	driver.manage().window().maximize();
	driver.get("https://www.irctc.co.in/nget/train-search");
    Thread.sleep(5000);
	Alert alert=driver.switchTo().alert();
	alert.dismiss();
	driver.findElement(By.id("origin")).click();
	driver.findElement(By.id("origin")).sendKeys("PUNE");
	driver.findElement(By.id("//li[@role=\"option\"][1]")).click();
	driver.findElement(By.id("//input[@class=\"ng-tns-c57-51 ui-inputtext ui-widget ui-state-default ui-corner-all ui-autocomplete-input ng-star-inserted\"]"));
	
	}
}
