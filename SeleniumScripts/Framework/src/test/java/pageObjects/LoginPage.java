package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
	
	
	public LoginPage(WebDriver driver){
			
			super(driver);
		}
	
	Actions action=new Actions(driver);

	
	 @FindBy(xpath="(//h6[normalize-space()='Dashboard'])[1]")
		public WebElement txt_dashboard;
	 
	 @FindBy(xpath="//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']")
		public WebElement txt_dropdown;
	 

	 
	 @FindBy(xpath="//a[normalize-space()='Logout']")
		public WebElement btn_logout;
	 
	//a[normalize-space()='Logout']
	 
	
	
	 
	 public boolean isDashboardMessageExists() {
		 
try {
	
	return(txt_dashboard.isDisplayed());
		
}
 catch(Exception e) {
		 
		return false;
		 
		 
	 }

	 }
	 

 
 public void clickLogOut() throws InterruptedException {
	
	 //action.moveToElement(txt_dropdown).perform();
	 //action.contextClick(txt_dropdown).perform();
	
	 
	 txt_dropdown.click();
	 btn_logout.click();
		 
	 }
	 
	
	 
	 
	 
}
