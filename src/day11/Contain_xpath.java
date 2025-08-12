package day11;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Contain_xpath {

    public static void main(String[] args) throws InterruptedException {
        // Set system property if required (depends on your setup)
        // System.setProperty("webdriver.chrome.driver", "path/to/chromedriver");

        WebDriver driver = new ChromeDriver();
        driver.get("https://in.indeed.com/?r=us");
        driver.manage().window().maximize();
        Thread.sleep(3000);

        // Using XPath with contains to click the "Find jobs" button
        driver.findElement(By.xpath("//button/span[contains(text(), 'Find jobs')]")).click();  
        }
}
