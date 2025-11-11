package Selenuim;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AllOptions {

	public static void main(String[] args)
	  {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://www.irctc.co.in/nget/train-search");
	    WebElement listBox = driver.findElement(By.className("ui-corner-all ui-dropdown-open"));

	    Select select=new Select(listBox);
	    List<WebElement> allOptions = select.getOptions();
	    HashSet<String> allText=new HashSet<String>();

	    for(int i=0;i<allOptions.size();i++)
	    {
	      String text = allOptions.get(i).getText();
	      allText.add(text);
	    }
	   for(Object o:allText)
	   {
	    System.out.println(o);
	   }
	  }
}
