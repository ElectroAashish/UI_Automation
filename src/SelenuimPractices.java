import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelenuimPractices {
	
	public static void main(String[] args) {
		
		 WebDriver driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.get("https://nichethyself.com/tourism/home.html");
	        driver.manage().window().maximize();
	       driver.findElement(By.cssSelector("a[href='customised.html']")).click();
	       WebElement dropdown=driver.findElement(By.xpath("//select[@id='days']"));
	       Select sl=new Select(dropdown);	
	       sl.selectByContainsVisibleText("Home Stay");
	       driver.findElement(By.xpath("//input[@value='England'")).click();
	       driver.findElement(By.xpath("//button[@onclick='window.open(&quot;contact.html&quot;,&quot;Contact&quot;,&quot;width=500,height=500&quot;);'")).click();
	       
	       
	}

}
