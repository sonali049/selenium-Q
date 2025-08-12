package day6;



import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;

public class Webpage_pos {

	public static void main(String[] args)  throws InterruptedException{
		// TODO Auto-generated method stub

		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		Dimension dim=new Dimension(300, 650);
		driver.manage().window().setSize(dim);
		 Thread.sleep(3000);
		 Point p=new Point(300,100);
		 driver.manage().window().setPosition(p);
		
		
	}

}
