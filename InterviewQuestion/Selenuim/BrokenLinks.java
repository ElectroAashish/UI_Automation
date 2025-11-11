package Selenuim;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class BrokenLinks {
	/*
	 * - Collects all anchor tags. 
	 * - Extracts the href attribute. 
	 * - Sends a HEAD request to each URL. 
	 * - Flags links with response codes 400 and above as broken.
	 */
	public class BrokenLinksChecker {
	    public static void main(String[] args) throws Exception {
	        System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");
            WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
            driver.get("https://example.com"); // Replace with your target URL

	        List<WebElement> links = driver.findElements(By.tagName("a"));

	        for (WebElement link : links) {
	            String url = link.getAttribute("href");

	            if (url == null || url.isEmpty()) {
	                System.out.println("URL is empty or not configured.");
	                continue;
	            }
	            HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
	            connection.setRequestMethod("HEAD");
	            connection.connect();
	            int responseCode = connection.getResponseCode();

	            if (responseCode >= 400) {
	                System.out.println(url + " is a broken link.");
	            } else {
	                System.out.println(url + " is a valid link.");
	            }
	        }
	        driver.quit();
	    }
	}
}
