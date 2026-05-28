package testNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	
	WebDriver driver;
	
	//constructor
	
	LoginPage(WebDriver driver){
		
		this.driver=driver;
	}
	
	
	//locators

    By txt_username=By.xpath("//input[@placeholder='Username']");
    By txt_password=By.xpath("//input[@placeholder='Password']");
    By btn_login=By.xpath("//button[normalize-space()='Login']");
    
  
	
   //Action /metods
    
    public void setUserName(String username) {
    	
    	driver.findElement(txt_username).sendKeys(username);
    	
    	//driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(username);
    }
	
    
	public void setPassword(String password) {
	    	
	    	driver.findElement(txt_password).sendKeys(password);
	    }
	
	
	public void clickLogin() {
		
		driver.findElement(btn_login).click();
	}
}
