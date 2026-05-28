package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	public	static WebDriver driver;
		
		 public LoginPage(WebDriver driver){
				
			 this.driver=driver;
				
				PageFactory.initElements(driver, this); 
			}
			
		   @FindBy(xpath="//input[@placeholder='Username']")
			public WebElement txt_username;
			
			@FindBy(xpath="//input[@placeholder='Password']")
			public WebElement txt_password;
			
			@FindBy(xpath="//button[normalize-space()='Login']")
			public WebElement btn_login;
			
			 @FindBy(xpath="(//h6[normalize-space()='Dashboard'])[1]")
				public WebElement txt_dashboard;
			 
			 @FindBy(xpath="//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")
				public WebElement txt_dropdown;
			 

			 
			 @FindBy(xpath="//a[normalize-space()='Logout']")
				public WebElement btn_logout;
			 
			
			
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
			
			
        public void clickLogout() {
				
		    	 txt_dropdown.click();
		    	 btn_logout.click();
			}
		   

	}


