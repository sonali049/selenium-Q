package facebook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;




public class fb_img {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// System.setProperty("webdriver.chrome.driver", "path/to/chromedriver.exe");

	       
		 WebDriver  driver = new ChromeDriver();

	      
	        driver.manage().window().maximize();

	       
	        driver.get("https://www.facebook.com/");

	        try {
	           
	            WebElement img = driver.findElement(By.xpath("//img[contains(@alt,'Facebook')]"));

	           
	            if (img.isDisplayed()) {
	                System.out.println("Image is displayed");
	            }
	            else {
	            	System.out.println("Image is not  displayed");
	            }
	        }
	        catch(Exception e) {
	            System.out.println("Image not found or error occurred: " + e.getMessage());
	        	
	        }
	        driver.quit();
		
	}


}
