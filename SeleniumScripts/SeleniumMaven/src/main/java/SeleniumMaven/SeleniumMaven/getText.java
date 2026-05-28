package SeleniumMaven.SeleniumMaven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class getText {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 WebDriverManager.chromedriver().setup();
			
			WebDriver driver =new ChromeDriver();
			
    	driver.get("https://admin-demo.nopcommerce.com/login");
    	
    	WebElement email=driver.findElement(By.id("Email"));
    	
    	//capturing text from inputbox
    	
    	System.out.println(email.getAttribute("value"));
    	
    	email.clear();
    	
    	email.sendKeys("admin123@gamil.com");
    	
    	System.out.println(email.getAttribute("value"));
    	
    	
    	System.out.println(email.getText());  //empty  return the value of the text
    	
    	//get attribute can be  used in any element
    	
    	//text inner text in button etc
    	
    	//Login
    	
    	WebElement login=driver.findElement(By.xpath("//button[@class='button-1 login-button']"));
    	
    	System.out.println(login.getText());
    	
    	//login.click();
    	
    	WebElement login1=driver.findElement(By.xpath("//div[@class='page-title']"));

    	System.out.println(login1.getText());
    	
    	
    	

	}

}
