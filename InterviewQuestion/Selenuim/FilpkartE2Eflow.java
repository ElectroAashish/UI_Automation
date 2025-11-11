package Selenuim;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FilpkartE2Eflow {
	@Test
	public static void method1() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		WebElement serch=driver.findElement(By.name("q"));
		serch.sendKeys("samsung tv");
		serch.sendKeys(Keys.ENTER);
		String windos1=driver.getWindowHandle();
		WebElement product=driver.findElement(By.className("KzDlHZ"));
		product.click();
		Set<String> windos2=driver.getWindowHandles();
		for(String w1:windos2) {
			if(w1!=windos1) {
				driver.switchTo().window(w1);
			}
		}
		driver.findElement(By.className("QqFHMw vslbG+ _3Yl67G _7Pd1Fp")).click();
		
		//WebElement login=driver.findElement(By.xpath[//@alt]("login"));
		//login.submit();
	}
}
