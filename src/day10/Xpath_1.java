package day10;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath_1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
 ChromeDriver driver=new ChromeDriver();
 driver.get("https://in.indeed.com/?from=gnav-homepage");
 driver.manage().window().maximize();
 Thread.sleep(3000);
 // //*[@id='text-input-what']
 driver.findElement(By.xpath("//*[@id='text-input-what']")).sendKeys("manula testing");
 
 
 
 
	}

}
