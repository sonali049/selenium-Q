package day7;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webform {

	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
ChromeDriver driver=new ChromeDriver();
driver.get("https://www.selenium.dev/selenium/web/web-form.html");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		//findElement() :method
		//id :locator name
		//sendkeys() :value put in input box
		//by id
		driver.findElement(By.id("my-text-id")).sendKeys("ram");
		//by name
		driver.findElement(By.name("my-text")).sendKeys("ram");
	}

}
