package day10;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class alert {
	 public static void main(String[] args) throws InterruptedException {
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://demo.automationtesting.in/Alerts.html");

	        driver.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
	        Thread.sleep(1000);

	        Alert alert = driver.switchTo().alert();
	        System.out.println("Alert text: " + alert.getText());
	        alert.accept(); // Click OK
	        Thread.sleep(1000);
	        driver.quit();
	    }

}
