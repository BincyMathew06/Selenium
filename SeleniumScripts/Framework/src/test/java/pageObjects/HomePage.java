package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
	

	//constructor
	
   public HomePage(WebDriver driver){
		
		super(driver);
	}
	
   @FindBy(xpath="//input[@placeholder='username']")
	public WebElement txt_username;
	
	@FindBy(xpath="//input[@placeholder='password']")
	public WebElement txt_password;
	
	@FindBy(xpath="//button[normalize-space()='Login']")
	public WebElement btn_login;
	
	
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
