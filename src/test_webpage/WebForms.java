package test_webpage;

import java.nio.channels.SelectableChannel;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class WebForms {
public static void main(String[] args) throws InterruptedException {
	
	ChromeDriver driver=new ChromeDriver();
	driver.get("https://www.selenium.dev/selenium/web/web-form.html");
	driver.manage().window().maximize();
	Thread.sleep(3000);
	
	
	
	//driver.get(By.ByXPath("//h1[@class='display-6']"));
	WebElement we=driver.findElement(By.xpath("//h1[@class='display-6']"));
	String first_name=we.getText();
	System.out.println(first_name);
	//validation
	if(first_name.equals("Web form")) {
	
		System.out.println("test case pass");
	}
	else {
		System.out.println("test case fail");
	}
	// filing a particular box
	driver.findElement(By.id("my-text-id")).sendKeys("hello");
	driver.findElement(By.name("my-password")).sendKeys("hello123");
	
	// on given link
	driver.findElement(By.linkText("Return to index")).click();
	Thread.sleep(3000);
	driver.findElement(By.linkText("blank.html")).click();
	
	driver.navigate().back();
	
	Thread.sleep(3000);
	driver.navigate().back();
	
	//dropdown --- select keyword
	WebElement we1=driver.findElement(By.name("my-select"));
	
	Select sel=new Select(we1);
	sel.selectByVisibleText("Two");
	
	
	//browse  fun
	driver.findElement(By.name("my-file")).sendKeys("C:\\Users\\91870\\OneDrive\\Desktop\\");
	
	//checkbox
	driver.findElement(By.id("my-check-1")).click();
	//submit button
	driver.findElement(By.xpath("//button[contains(text(),Submit)]")).click();
}

}
