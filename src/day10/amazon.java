package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class amazon{
	 public static void main(String[] args) throws InterruptedException {
			//System.setProperty("webdriver.chrome.driver", "path/to/chromedriver.exe");

		    // Launch Chrome
		    WebDriver driver = new ChromeDriver();

		    // Maximize browser window
		    driver.manage().window().maximize();

		    // Go to Amazon
		    driver.get("https://www.amazon.in");

		    // Search for "phone"
		    WebElement searchBox = driver.findElement(By.id("twotabsearchtextbox"));
		    searchBox.sendKeys("phone");
		    driver.findElement(By.id("nav-search-submit-button")).click();

		    // Wait for results to load
		    Thread.sleep(3000);

		    
		 
		  
		    // Locate and click "Apple" brand filter (You may need to adjust XPath based on structure)
		    WebElement appleBrand = driver.findElement(By.xpath("//span[text()='Apple']"));
		    appleBrand.click();

		    System.out.println("Clicked on Apple brand filter");

		    // Print XPath (For demo, showing hardcoded XPath used above)
		    System.out.println("XPath used: //span[text()='Apple']");

		    // Wait to see the result
		    Thread.sleep(5000);

		    // Close the browser
		    driver.quit();
		}
}