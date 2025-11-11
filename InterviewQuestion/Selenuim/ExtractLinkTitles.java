package Selenuim;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

	public class ExtractLinkTitles {

		    public static void main(String[] args) {
		        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.get("https://example.com"); // Replace with your target URL

		        List<WebElement> links = driver.findElements(By.tagName("a"));
		        System.out.println("Total links found: " + links.size());

		        for (WebElement link : links) {
		            String title = link.getAttribute("title");
		            if (title != null && !title.trim().isEmpty()) {
		                System.out.println("Link Title Attribute: " + title);
		            }
		        }

		        driver.quit();
		    }
	    }
