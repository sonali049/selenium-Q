package day17;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://in.indeed.com/?r=us");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.id("text-input-what")).sendKeys("Testing");
	}

}
