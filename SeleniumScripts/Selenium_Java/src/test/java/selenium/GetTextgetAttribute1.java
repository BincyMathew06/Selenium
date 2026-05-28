 package selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class GetTextgetAttribute1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

			
			WebDriver driver =new ChromeDriver();
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(6));
			
			driver.get("http://www.amazon.in");
			
			driver.manage().window().maximize();
			
			
			String a= "//span[@class='nav-line-2 ']";
	        String sign="//span[text()='Sign in']";
	        
	    	WebElement c=driver.findElement(By.xpath(a));
			
			WebElement c1=driver.findElement(By.xpath(sign));
			
			Actions action = new Actions(driver);
			
			//mouseover
			
			action.moveToElement(c).perform();
			
			c1.click();
			
			Thread.sleep(3000);  
			
			String email="//input[@id='ap_email_login']";
			
			WebElement c2=driver.findElement(By.xpath(email));
			
			//from here
			//c2.clear();
			c2.sendKeys("bincymathew06@gmail.com");
			System.out.println(c2.getAttribute("value"));
			
			// to get the value of innertext
			System.out.println(c2.getText());
			System.out.println(c2.getAttribute("id"));
			
			driver.manage().deleteAllCookies();

	}

}
