package webelement2;

import org.openqa.selenium.chrome.ChromeDriver;

public class open_url {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ChromeDriver driver=new ChromeDriver();
// using .get or by local variable
driver.get("https://www.google.com/");

driver.manage().window().maximize();
driver.close();  //current page ko close krega
driver.quit(); //if more web page then close all


	}

}
