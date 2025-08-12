
package day19;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseOver {

	public static void main(String[] args) throws InterruptedException,IOException {
		

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		Actions actions=new Actions(driver);
WebElement	we=driver.findElement(By.id("nav-link-accountList-nav-line-1"));
		actions.moveToElement(we).perform();
		Thread.sleep(3000);
		driver.findElement(By.linkText("Your Account")).click();
}
}