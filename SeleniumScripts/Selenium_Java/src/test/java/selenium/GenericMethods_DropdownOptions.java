package selenium;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GenericMethods_DropdownOptions {
	
	
	static WebDriver driver;
	
	  public static WebElement getElement(By locator) {
		return driver.findElement(locator);
		  
	  
	  }
	
	   public static void selectDropDown(WebElement locator,String value) {
		   
		   Select s=new Select(locator);
		   
		   List<WebElement> allOptions=s.getOptions();
	        
	        for(WebElement option :allOptions) {
	        	
	        	System.out.println(option.getText());
	        	
	        	if(option.getText().equals(value)) {
	        		
	        		option.click();
	        		
	        		break;
	        	}
	        }
		   
	   }
		   
	    
		   
		   public static void teardown(WebDriver driver) {
			   
			   driver.close();
		   }
   


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 driver=new ChromeDriver();

		 driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
         driver.manage().window().maximize();
        
       // WebElement dropdwn=driver.findElement(By.id("dropdown-class-example"));
        
       // List<WebElement> options=driver.findElements(By.tagName("option"));
        
         
         WebElement element=  driver.findElement(By.id("dropdown-class-example"));
      
         selectDropDown(element,"Option1");
         selectDropDown(element,"Option2");
         selectDropDown(element,"Option3");
        
        // teardown(driver);
	}

}
