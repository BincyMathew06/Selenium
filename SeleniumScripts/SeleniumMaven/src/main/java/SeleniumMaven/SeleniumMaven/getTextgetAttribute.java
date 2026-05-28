package SeleniumMaven.SeleniumMaven;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getTextgetAttribute {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 WebDriverManager.chromedriver().setup();
			
			WebDriver driver =new ChromeDriver();
			
			driver.get("http://www.amazon.in");
			
			String a= "//a[@id='nav-link-accountList']";
			
			
	        String sign="//span[text()='Sign in']";
	        
	    	WebElement c=driver.findElement(By.xpath(a));
			
			WebElement c1=driver.findElement(By.xpath(sign));
			
			Actions action = new Actions(driver);
			
			//mouseover
			
			action.moveToElement(c).perform();
			
			c1.click();
			
			  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
			
			String email="//input[@id='ap_email_login']";
			
			WebElement c2=driver.findElement(By.xpath(email));
			
			//from here
			//c2.clear();
			c2.sendKeys("bincymathew06@gmail.com");
			System.out.println(c2.getAttribute("Value"));

	}

}
