package day5;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;

//import java.awt.Dimension;

import org.openqa.selenium.chrome.ChromeDriver;

public class dimension {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
ChromeDriver driver=new ChromeDriver();
driver.get("https://www.google.com/");
driver.manage().window().maximize();
Thread.sleep(3000);
//set size of window
		Dimension dim_obj=new Dimension(400,600);
		driver.manage().window().setSize(dim_obj);
		//get height and width of the window
		Dimension d=driver.manage().window().getSize();
		int h=d.getHeight();
		System.out.println(h);
		int w=d.getWidth();
		System.out.println(w);
		
		
		// want to access component of any webpage like search bra o rnay button
	WebElement we=	driver.findElement(By.xpath("//textarea[@id='APjFqb']"));
	int wid=we.getRect().getWidth();
	int hei=we.getRect().getHeight();
	System.out.println("wid = " + wid);
	System.out.println("hei = " + hei);
	}

}
