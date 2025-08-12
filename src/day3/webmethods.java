package day3;

//import javax.swing.plaf.basic.BasicInternalFrameTitlePane.MaximizeAction;

import org.openqa.selenium.chrome.ChromeDriver;

public class webmethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		//current title
		String title=driver.getTitle();
		System.out.println("title = " + title);
		

		//current url
		String curl=driver.getCurrentUrl();
		System.out.println("url = " + curl);
		
		//
		String pagesource=driver.getPageSource();
		System.out.println("pagesource = " + pagesource);
	
	}

}
