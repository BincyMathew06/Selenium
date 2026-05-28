package selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GenericMethods_Dropdown {
	
	
	static WebDriver driver;
	
	  public static WebElement getElement(By locator) {
		return driver.findElement(locator);
		  
	  
	  }
	
	   public static void selectDropDown(By locator,String type,String value) {
		   
		   
		   Select s=new Select(getElement(locator)); 
		   
		   switch(type) {
		   
		   case "index":
			   
			   s.selectByIndex(Integer.parseInt(value));
		  break;
		   
		   
	     case "value":
		   
		   s.selectByValue(value);
		   
		   break;
		   
	     case "text":
			   
			   s.selectByVisibleText(value);
			   
		  break;  
		
		  default:
			
			System.out.println("Please pass correct selection criteria");
			
			break;
		   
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
        
         
         By selectclass=  By.id("dropdown-class-example");
      
         selectDropDown(selectclass,"index","3");
         selectDropDown(selectclass,"value","option2");
         selectDropDown(selectclass,"text","Option1");
        
         teardown(driver);
	}

}
