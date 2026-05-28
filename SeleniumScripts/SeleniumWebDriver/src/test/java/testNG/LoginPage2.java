package testNG;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

public class LoginPage2 {
	WebDriver driver;
	
	//constructor
	
	LoginPage2(WebDriver driver){
		
		this.driver=driver;
		
		PageFactory.initElements(driver, this);  //MANDATORY
	}
	
	
	//locators

   /* By txt_username=By.xpath("//input[@placeholder='Username']");
    By txt_password=By.xpath("//input[@placeholder='Password']");
    By btn_login=By.xpath("//button[normalize-space()='Login']");*/
	
	@FindBy(xpath="//input[@placeholder='Username']")
	public WebElement txt_username;
	
	@FindBy(xpath="//input[@placeholder='Password']")
	public WebElement txt_password;
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	public WebElement btn_login;
	
	@FindBy(tagName="a")
	List<WebElement> Links;
    
	//Another one
	@FindBy(how=How.XPATH , using="//input[@placeholder='Username']")
	public WebElement txt_username1;
	
   //Action /metods
    
    public void setUserName(String username) {
    	
    	txt_username.sendKeys(username);
    	
    	//driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys(username);
    }
	
    
	public void setPassword(String password) {
	    	
	    	txt_password.sendKeys(password);
	    }
	
	
	public void clickLogin() {
		
		btn_login.click();
	}
}
