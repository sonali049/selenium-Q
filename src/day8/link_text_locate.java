package day8;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class link_text_locate {
	public static void main(String[] args) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://in.indeed.com/?r=us");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Company reviews")).click();
	}

}
