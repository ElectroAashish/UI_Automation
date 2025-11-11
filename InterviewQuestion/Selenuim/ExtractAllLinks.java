package Selenuim;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class ExtractAllLinks {
    public static void main(String[] args) {
    	
    	WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        // Navigate to the webpage
        driver.get("https://www.irctc.co.in/nget/train-search");

        // Locate all links using <a> tags
        List<WebElement> links = driver.findElements(By.tagName("a"));

        // Print total number of links
        System.out.println("Total links found: " + links.size());

        // Loop through each link and print the href attribute
        for (WebElement link : links) {
            System.out.println(link.getAttribute("href"));
        }

        // Close the browser
        driver.quit();
    }
}