package day12;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Start_withxpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://omayo.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//p[starts-with(text(),'PracticeAutomationHere')]")).click();

	}

}
